#!/bin/bash

echo "===================================="
echo " Personal Library Management System"
echo "===================================="
echo

echo "Compiling Java files..."
javac *.java

if [ $? -ne 0 ]; then
    echo
    echo "ERROR: Compilation failed!"
    echo "Please check your Java installation and code."
    exit 1
fi

echo "Compilation successful!"
echo
echo "Starting the application..."
echo
java Main

echo
echo "Application closed."