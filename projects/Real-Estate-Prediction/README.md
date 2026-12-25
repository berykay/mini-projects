# Real Estate Price Prediction

Predicts house prices in the United States from size, rooms, land and location. Solo project for the BIL 470 machine learning course (2023).

I cleaned the data, removed outliers and compared five models. R² on the test split, as printed in the notebook:

| Model | R² |
|---|---|
| Random Forest | 0.99 |
| K-Nearest Neighbors | 0.98 |
| Neural network | 0.55 |
| Decision Tree | 0.48 |
| Linear Regression | 0.32 |

- [Notebook](real-estate-price-prediction.ipynb)
- [Report](report.docx) (Turkish)
- [Video](https://youtu.be/43QrRseK0cU) (Turkish)

To run it, download the [USA Real Estate Dataset](https://www.kaggle.com/datasets/ahmedshahriarsakib/usa-real-estate-dataset) from Kaggle and save it next to the notebook as `realtor-data.csv`. Kaggle may have a newer version, so results can differ.
