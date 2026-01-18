#!/bin/bash

# Docx to Markdown Converter using Pandoc
# Converts Docx from lession-*/excercises/ to lession-*/exports/
# Extracts images to lession-*/exports/media/

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Check if pandoc is installed
if ! command -v pandoc &> /dev/null; then
    echo -e "${RED}Error: pandoc is not installed${NC}"
    echo "Please install pandoc: sudo apt-get install pandoc (Ubuntu/Debian) or brew install pandoc (macOS)"
    exit 1
fi

# Parse arguments
FORCE=false
SPECIFIC_LESSON=""

for arg in "$@"; do
    if [[ "$arg" == "--force" ]] || [[ "$arg" == "-f" ]]; then
        FORCE=true
    elif [[ "$arg" =~ ^[0-9]+$ ]]; then
        SPECIFIC_LESSON="$arg"
    else
        echo -e "${RED}Invalid argument: $arg${NC}"
        echo "Usage: $0 [lesson_number] [--force|-f]"
        echo "  lesson_number: Process only specific lesson (e.g., 1 for lession-1)"
        echo "  --force, -f: Overwrite existing markdown files"
        exit 1
    fi
done

# Get script directory
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

# Find lessons to process
if [[ -n "$SPECIFIC_LESSON" ]]; then
    LESSONS=("lession-$SPECIFIC_LESSON")
    if [[ ! -d "$SCRIPT_DIR/lession-$SPECIFIC_LESSON" ]]; then
        echo -e "${RED}Error: lession-$SPECIFIC_LESSON not found${NC}"
        exit 1
    fi
else
    # Find all lession-* directories
    LESSONS=($(find "$SCRIPT_DIR" -maxdepth 1 -type d -name "lession-*" | sort | xargs -n 1 basename))
fi

if [[ ${#LESSONS[@]} -eq 0 ]]; then
    echo -e "${YELLOW}No lession-* folders found${NC}"
    exit 0
fi

echo -e "${BLUE}=== Docx to Markdown Converter ===${NC}"
echo -e "Force overwrite: ${FORCE}"
echo -e "Lessons to process: ${#LESSONS[@]}"
echo ""

# Statistics
TOTAL_CONVERTED=0
TOTAL_SKIPPED=0
TOTAL_FAILED=0

# Process each lesson
for lesson in "${LESSONS[@]}"; do
    lesson_path="$SCRIPT_DIR/$lesson"
    excercises_path="$lesson_path/excercises"
    exports_path="$lesson_path/exports"
    
    echo -e "${BLUE}Processing $lesson...${NC}"
    
    # Check if excercises folder exists
    if [[ ! -d "$excercises_path" ]]; then
        echo -e "${YELLOW}  No excercises folder found, skipping${NC}"
        continue
    fi
    
    # Create exports folder if it doesn't exist
    mkdir -p "$exports_path"
    
    # Find all Docx files
    docx_files=($(find "$excercises_path" -maxdepth 1 -type f -name "*.docx"))
    
    if [[ ${#docx_files[@]} -eq 0 ]]; then
        echo -e "${YELLOW}  No Docx files found${NC}"
        continue
    fi
    
    echo -e "  Found ${#docx_files[@]} Docx file(s)"
    
    # Process each Docx
    for docx in "${docx_files[@]}"; do
        filename=$(basename "$docx" .docx)
        md_file="$exports_path/${filename}.md"
        
        # Check if markdown file already exists
        if [[ -f "$md_file" ]] && [[ "$FORCE" == false ]]; then
            echo -e "  ${YELLOW}⊘${NC} Skipped: $filename.docx (already exists)"
            ((TOTAL_SKIPPED++))
            continue
        fi
        
        # Convert Docx to Markdown
        echo -e "  ${BLUE}→${NC} Converting: $filename.docx"
        
        # Change to exports directory for relative media paths
        cd "$exports_path"
        
        if pandoc "$docx" -f docx --extract-media="./media-$filename" -o "$md_file" 2>/dev/null; then
            echo -e "  ${GREEN}✓${NC} Success: $filename.md"
            ((TOTAL_CONVERTED++))
        else
            echo -e "  ${RED}✗${NC} Failed: $filename.docx"
            ((TOTAL_FAILED++))
        fi
        
        # Return to script directory
        cd "$SCRIPT_DIR"
    done
    
    echo ""
done

# Summary
echo -e "${BLUE}=== Conversion Summary ===${NC}"
echo -e "${GREEN}Converted: $TOTAL_CONVERTED${NC}"
if [[ $TOTAL_SKIPPED -gt 0 ]]; then
    echo -e "${YELLOW}Skipped: $TOTAL_SKIPPED${NC}"
fi
if [[ $TOTAL_FAILED -gt 0 ]]; then
    echo -e "${RED}Failed: $TOTAL_FAILED${NC}"
fi

exit 0
