# Life Link – Blood Bank Inventory Management System

A Java 17 console application for managing donor records, blood inventory, and blood requests. Data is stored locally in CSV files.

## Features
- Administrator login (academic demonstration credentials: `admin` / `admin123`)
- Register and list donors
- Search donors by blood group
- Add and view blood stock
- Create blood requests
- Approve or reject pending requests
- Fulfil approved requests and automatically update inventory
- Persistent local CSV storage

## Project structure
- `src/` – Java source files
- `bin/` – compiled `.class` files
- `data/` – runtime CSV data files
- `doc/` – abstract and architecture documentation

## Requirements
- Java Development Kit (JDK) 17 or later

## Compile
Run these commands from the project root:

```bash
javac -d bin -sourcepath src src/Main.java
```

## Run

```bash
java -cp bin Main
```

## Demo login
- Username: `admin`
- Password: `admin123`

Change the demonstration credentials before any real deployment. This project is an academic prototype and is not a clinical blood-bank release or compatibility system.
