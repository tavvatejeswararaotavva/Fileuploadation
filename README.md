Project Name: fileupload and download

A simple Spring Boot application that supports:

 Uploading files (normal multipart upload)

 Downloading files

 Saving uploaded files to an uploads/ directory

 REST API endpoints for upload & download

 Easy to extend for multiple files, delete API, S3 upload, etc.

 Features
 1. Normal Multipart File Upload

Uses Spring Boot’s MultipartFile

Stores files in a local directory

Supports any file type (PDF, images, docs, etc.)

 2. File Download API

Downloads file by filename

Supports special characters using {filename:.+}

Returns file with Content-Disposition: attachment header

 3. Configurable Upload Directory

Handled via:

file.upload-dir=uploads

 4. Spring Boot 4 Compatible

Works with Spring Boot 4.0+ (new dispatcher, new error handling system).

Project Structure
src/main/java/com/fileupload/fileupload
├── Controller
│    └── FileController.java
├── service
│    └── FileStorageService.java
└── FileuploadApplication.java

src/main/resources
└── application.properties

uploads/
└── <saved files>



 API Testing
▶ 1. Upload File

POST

http://localhost:8585/files/upload


Body → form-data

Key	Type	Value
file	File	Choose a file

Response:

file uploaded sample.pdf

▶ 2. Download File

GET

http://localhost:8585/files/download/sample.pdf


Browser → downloads file
Postman → raw PDF binary (normal)
Use Save Response → Save to file to download

 How It Works Internally
🔹 Upload Flow

User sends file via multipart request.

MultipartFile is received in controller.

Controller calls FileStorageService.storeFile().

File is saved into uploads/ folder.

Filename is returned.

🔹 Download Flow

User sends GET with filename.

Controller calls getFilePath(filename).

File path converted to UrlResource.

File returned with Content-Disposition: attachment.

Future Improvements (Optional)

You can extend this project with:

Upload multiple files

Delete file

List all uploaded files

Store metadata in DB (filename, size, upload time)

Upload to AWS S3

Frontend (React/Angular) UI

Authentication + JWT for secure uploads

Just tell me if you want any of these!

 Conclusion

This project gives you a clean, fully working Spring Boot file upload + download system using normal multipart upload.
It is easy to use, extend, and integrate with real-world applications.
