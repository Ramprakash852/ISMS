# International Student Management System 👩‍🎓

International Student Management System (ISMS) is a **Java Swing desktop application** that streamlines the end-to-end lifecycle of international student records—covering admission, ongoing updates, and off-boarding. Built for campus administrators, it delivers an intuitive GUI, rapid database interactions, and modular workflows that keep academic operations organized and compliant.

## 🌟 Feature Highlights

### Core Modules
- **🖥️ Animated Welcome Screen (`Main`)**: Engaging splash window that routes users to secure login.
- **🔐 Admin Login (`Login`)**: Database-backed credential check that gates access to student data.
- **🧭 Navigation Hub (`Home`)**: Central dashboard that routes to add, view, update, and remove student flows.
- **📝 Student Onboarding (`Addstudent`)**: Guided data entry with date picker, random admission number generation, and instant persistence.
- **📊 Record Browser (`Viewstudent`)**: Admission-number search, table view via `DbUtils`, and one-click printing.
- **✏️ Data Maintenance (`Updatestudent`)**: Pre-populated forms for rapid edits to contact and academic details.
- **🗑️ De-provisioning (`Removestudent`)**: Safe record deletion with confirmation and dashboard redirect.

### Productivity Enhancers
- **📅 Date Picker Integration** using `JDateChooser` for consistent date input.
- **📄 Table Rendering** powered by `rs2xml.jar` for converting JDBC results into Swing tables.
- **📦 Modular Class Design** to keep UI, navigation, and persistence concerns separated.

### User Experience
- **🎯 Intuitive Layouts** with clearly labeled fields, call-to-action buttons, and consistent styling.
- **🖼️ Branded Visuals** via bundled image assets that enhance the interface.
- **⚡ Responsive Feedback**: Success/error dialogs keep administrators informed about each operation.

## 🛠️ Technology Stack

### Desktop UI
- **Java 8+**: Primary programming language.
- **Swing & AWT**: GUI components, layout, and event handling.

### Database & Connectivity
- **MySQL**: Persistent storage for login and student records.
- **JDBC**: Database connectivity using the MySQL connector.

### Supporting Libraries (see `lib/`)
- `mysql-connector-java-8.0.28.jar`
- `rs2xml.jar`
- `jcalendar-tz-1.3.3-4.jar`

### Development Tooling
- **JDK `javac`**: Compilation.
- **Any Java-friendly IDE** (IntelliJ IDEA, Eclipse, VS Code + Java extensions).

## 🚀 Getting Started

### 1. Prerequisites
1. Install **JDK 8 or newer** and ensure `java`/`javac` are on your `PATH`.
2. Install **MySQL Server** and create a user with privileges to manage schemas/tables.
3. Download or verify the presence of the required JARs inside the `lib/` directory.
4. Confirm that image assets (`Main.jpg`, `Login.jpg`, `Home.jpg`) remain on the classpath.

### 2. Clone the Repository
```powershell
Set-Location "c:\Users\chitt\Documents\Rp\reset"
# If the project is already present, skip the clone step.
```

### 3. Configure Database Access
1. Open `src\conn.java`.
2. Update the JDBC URL, username, and password to match your environment.
3. Consider externalizing credentials using environment variables or configuration files for production deployments.

## 🗄️ Database Setup

Execute the following SQL statements in your MySQL client:

```sql
CREATE DATABASE IF NOT EXISTS studentmanagementsystem;
USE studentmanagementsystem;

CREATE TABLE IF NOT EXISTS login (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(255) NOT NULL
);

INSERT INTO login (username, password)
VALUES ('admin', 'admin123'); -- Replace with a secure credential

CREATE TABLE IF NOT EXISTS student (
    Name            VARCHAR(100) NOT NULL,
    Father_Name     VARCHAR(100) NOT NULL,
    Date_of_Birth   VARCHAR(20)  NOT NULL,
    Address         VARCHAR(255) NOT NULL,
    Phone_No        VARCHAR(20)  NOT NULL,
    Email_ID        VARCHAR(100) NOT NULL,
    Batch           VARCHAR(20)  NOT NULL,
    Mis_No          VARCHAR(50)  NOT NULL,
    Course          VARCHAR(50)  NOT NULL,
    Branch          VARCHAR(100) NOT NULL,
    Addmission_No   VARCHAR(50)  PRIMARY KEY
);
```

> **Security Tip:** Store hashed passwords in the `login` table and rotate credentials periodically.


### IDE Quick Tips
- **IntelliJ IDEA / Eclipse**: Mark `lib/` jars as module dependencies and set the working directory to the project root.
- **VS Code**: Install the Java Extension Pack, configure the classpath in `.vscode/settings.json`, and use the built-in debugger.

## 📁 Project Layout

```plaintext
Java GUI/p1
├── README.md
├── bin/                     # Compiled bytecode output
├── lib/                     # Third-party jars (JDBC, DbUtils, JCalendar)
├── src/                     # Source code & assets
│   ├── Main.java            # Splash + entry point
│   ├── Login.java           # Authentication window
│   ├── Home.java            # Navigation dashboard
│   ├── Addstudent.java      # Create student records
│   ├── Viewstudent.java     # List/search/print students
│   ├── Updatestudent.java   # Modify existing records
│   ├── Removestudent.java   # Delete student entries
│   ├── conn.java            # JDBC connection helper
│   ├── *.jpg                # UI imagery
│   └── *.class              # (Optional) compiled artifacts
└── .vscode/                 # Editor configuration (if using VS Code)
```

## 🧭 Workflow Overview

1. **Welcome (`Main`)**
   - Animated banner and call-to-action that transitions to login.
2. **Authentication (`Login`)**
   - Validates credentials against the `login` table.
3. **Dashboard (`Home`)**
   - Presents navigation buttons for CRUD operations.
4. **Create (`Addstudent`)**
   - Collects detailed information and writes to `student` table.
5. **Read (`Viewstudent`)**
   - Displays all students, filters by admission number, and supports printing.
6. **Update (`Updatestudent`)**
   - Loads record details, allows editing of specific fields, and saves changes.
7. **Delete (`Removestudent`)**
   - Selects a student via dropdown and removes the record from the database.

## 🧪 Testing & Validation Suggestions
- **Database Connectivity**: Disconnect MySQL to confirm graceful error handling.
- **Form Validation**: Attempt submitting blank fields to plan future validation improvements.
- **Table Rendering**: Test with large datasets to ensure scrolling and printing remain performant.

## 🛡️ Security & Hardening Checklist
- **Externalize Secrets**: Move JDBC credentials out of source control.
- **Encrypt Passwords**: Hash admin passwords (e.g., BCrypt) before database insertion.
- **Role Management**: Extend login to support multiple roles with limited permissions.
- **Audit Logging**: Record CRUD events for compliance and traceability.

## 🧰 Troubleshooting
- **`ClassNotFoundException: com.mysql.cj.jdbc.Driver`**
  - Add the MySQL connector jar to both compile and runtime classpaths.
- **Images Fail to Load**
  - Ensure `.jpg` assets are available in the working directory or packaged into the jar.
- **`NullPointerException` on Date Picker**
  - Confirm `jcalendar` jar is on the classpath.
- **Authentication Always Fails**
  - Verify credentials in the `login` table and inspect SQL query logs.

## 📈 Roadmap Ideas
- [ ] Add role-based access controls (RBAC).
- [ ] Integrate input validation and mask sensitive fields.
- [ ] Support exporting student lists to CSV/PDF.
- [ ] Introduce search filters (course, batch, branch).
- [ ] Build automated tests for JDBC operations.
- [ ] Containerize app with Docker for easier deployment.

## 🤝 Contributing

1. Fork the repository.
2. Create a feature branch (`git checkout -b feature/improvement`).
3. Make changes with clear commit messages.
4. Verify compilation (`javac -cp ...`).
5. Submit a pull request detailing the change, testing steps, and screenshots if applicable.

## 📝 License
This project currently **does not include an explicit license**. Add one (e.g., MIT, Apache 2.0) before distributing or accepting external contributions.

## 🆘 Support
- **Email**: `chitti852852@gmail.com`
- Provide environment details (JDK version, OS, MySQL version) when requesting help.

## 🙏 Acknowledgments
- **Java Swing & AWT** for the robust desktop UI framework.
- **MySQL & JDBC** for reliable data persistence.
- **Toedter JCalendar** for the date picker component.
- **rs2xml** for simplifying table model creation from JDBC results.

---

**Made with ❤️ to simplify international student administration.**
