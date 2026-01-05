import argparse
import os
import zipfile


def extract_zip_files(zip_folder):
    if not os.path.isdir(zip_folder):
        raise SystemExit(f"Folder not found: {zip_folder}")

    for entry in os.listdir(zip_folder):
        if entry.lower().endswith(".zip"):
            zip_path = os.path.join(zip_folder, entry)
            folder_name = os.path.splitext(entry)[0]
            out_dir = os.path.join(zip_folder, folder_name)
            os.makedirs(out_dir, exist_ok=True)

            with zipfile.ZipFile(zip_path, "r") as zip_ref:
                zip_ref.extractall(out_dir)

            print(f"Extracted {entry} to {folder_name}.")


def main():
    parser = argparse.ArgumentParser(description="Extract all .zip files in a folder.")
    parser.add_argument(
        "zip_folder",
        nargs="?",
        default=".",
        help="Folder containing .zip files (default: current folder).",
    )
    args = parser.parse_args()
    extract_zip_files(args.zip_folder)


if __name__ == "__main__":
    main()