# extract_zip

A simple Python script that finds all `.zip` files in a folder and extracts each one into its own subfolder.

## Requirements
- Python 3 (recommended: 3.6+)

## Usage

Run in the current folder:

```bash
python extract_zip.py
```

Run for a specific folder:

```bash
python extract_zip.py "C:\path\to\zips"
```

## What it does
- Finds all `.zip` files in the folder
- Creates a folder for each `.zip` (same name as the file)
- Extracts the contents into that folder

## Notes
- If the target folder already exists, files are extracted into it.
