TMMC Programming Assignment - Vertical Line Counter

## Description

This application counts the number of vertical black lines in a black-and-white JPG image created using MS Paint.

## Compile

javac LineCounter.java

## Run

java LineCounter <absolute_image_path>

Example:
java LineCounter C:\TMMC_interview_assignment\img_1.jpg

## Output

The application outputs a single number representing the number of vertical black lines detected in the image.

Example Output:
1

## Error Handling

* The application requires exactly one command-line argument.
* If an invalid number of arguments is provided, an error message is displayed.
* Any exceptions encountered during execution are caught and displayed in the console.
