class Package {
    public void main(){
        System.out.println("Hello Package ??");
    }
}

/* What do you mean by package ??
A package is a group of related classes and interfaces organized together. or
a package is a mechanism used to group a set of related classes, interfaces, enumerations, and annotations into a single namespace.

Think of it like:
    📁 Folder in your system
    🏢 Department in a company
    📦 Feature module in a backend project
*/

/*
🏗 Real Production Example (Spring Boot)
Common structure:
    com.company.project
        ├── config
        ├── controller
        ├── service
        ├── repository
        ├── entity
        ├── dto
        ├── exception

Each package has responsibility.
*/

/*
🚀 Advanced Understanding (Senior Level)

In large backend systems:
    Each package = feature/module
    Each package hides internal logic
    Only expose public APIs

Example:
                user/
                order/
                payment/
                notification/

Each package independent.

This makes:
                ✔ Easy maintenance
                ✔ Easy refactoring
                ✔ Easy scaling
                ✔ Clean architecture
*/

/*
🧠 Important Rule (Industry Standard)
Package naming should:
    ✔ Be lowercase
    ✔ Follow reverse domain format

Example:
    If your domain is:
        mycompany.com

    Your package should be:
        package com.mycompany.projectname.service
*/

/*
🎯 Interview Question
Q: Can two classes with same name exist in Java?
Answer:
    Yes — if they are in different packages.
*/