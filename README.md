# etl-pipeline
This project implements an ETL (Extract–Transform–Load) pipeline using Java, Spring Boot, and Spring Batch. 
It extracts data from different sources MySQL databases, applies transformations, and then exports the results to files that are transferred via SFTP.

# Features
* Extract: Reads data from multiple MySQL databases. 
* Transform: Cleans, validates, and merges the datasets into a unified format. 
* Load:<br />
  * Writes processed data into CSV/Excel files.<br />
  * Automatically uploads files to an SFTP server for distribution. 
* Batch Processing: Uses Spring Batch for scheduling, chunk processing, and error handling. 
* Configurable: Database connections, SFTP credentials, and file paths are managed via application properties.

# Technologies
* Java 21
* Spring Boot
* Spring Batch 
* MySQL 
* SFTP 
* Maven

## Database Setup
To set up the project database:
1. Make sure MySQL is installed and running.
2. Open your MySQL client and execute using SQL file [db-setup.sql](src/main/resources/db-setup.sql):
```bash
mysql -u your_username -p < db-setup.sql