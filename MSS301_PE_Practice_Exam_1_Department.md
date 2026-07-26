# 1 Practical Exam for 2026 Spring – Practice Exam 1 (Department & Employee)

| **Subject Code** | MSS301 |
| --- | --- |
| **Subject Name** | Microservices với Spring Cloud |
| **Time** | 85 minutes |
| **Exam Type** | PE Practical Exam |

**Note**

a) Allow student to connect to Internet within **10 minutes** when setting up project at the beginning examination

b) Student can only use resources in local computer

---

# 2 Exam Requirements

Develop the following Microservices in Spring Boot, Spring Cloud and related libraries:

1. **Department Service** (Port 8081)
2. **Employee Service** (Port 8082)
3. **Company Gateway** (Port 8080)

---

## 2.1 Department Service

| Field | Value |
| --- | --- |
| **Project Name** | **<StudentID>DepartmentService** |
| **Requirements** | Develop the following services according to the specification on Spring Boot 3.4.x / 3.5.x MVC, OpenFeign, Spring JPA, MS SQL Server |

### 2.1.1 Configuration for application.properties

| **#** | **Items** | Value |
| --- | --- | --- |
| 1 | spring.datasource.password | sa |
| 2 | spring.datasource.username | sa |
| 3 | spring.datasource.url | jdbc:sqlserver://localhost:1433;databaseName=MSS301_2026_PE;encrypt=false; |
| 4 | server.port | 8081 |
| 5 | Context path is default | |
| 6 | Database name | MSS301_2026_PE |

### 2.1.2 Service Specification

#### 2.1.2.1 Data Transfer Objects (DTOs)

**ApiResponse**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | status | int | 1 (Success), 2 (Validation Failed), 3 (Duplicated), 4 (Not Found), 0 (Internal Error) |
| 2 | message | String | Message description |
| 3 | data | Object | Data object (single DTO, PageDTO, or null) |

**DepartmentDTO**

| **#** | **Attribute name** | **Type** | **Constraints / Validation** |
| --- | --- | --- | --- |
| 1 | departmentId | long | Auto generated |
| 2 | name | String | Required for Create, max 100 characters |
| 3 | location | String | Max 200 characters |
| 4 | managerName | String | Max 100 characters |
| 5 | establishedDate | java.util.Date | Pattern: `dd/MM/yyyy` |
| 6 | status | String | `ACTIVE` or `INACTIVE` |

**PageDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | size | int | Page size |
| 2 | page | int | Page index (0-indexed) |
| 3 | totalPages | int | Total pages |
| 4 | totalElements | long | Total elements |
| 5 | first | boolean | True if current page is first |
| 6 | last | boolean | True if current page is last |
| 7 | content | Object | List of DepartmentDTO |

#### 2.1.2.2 API Endpoints

**Controller Class**: `<StudentID>DepartmentController`

##### 1. Create Department
- **POST** `/api/departments`
- **Response Behavior**:
  - `201 | status: 1`: Department created successfully.
  - `400 | status: 2`: Data validation failed (missing name, length > 100).
  - `400 | status: 3`: Name is duplicated.
  - `500 | status: 0`: Internal server error.

##### 2. Update Department
- **PUT** `/api/departments/{departmentId}`
- **Response Behavior**:
  - `200 | status: 1`: Department updated successfully.
  - `400 | status: 2`: Data validation failed.
  - `400 | status: 4`: Department Id is not found.
  - `500 | status: 0`: Internal server error.

##### 3. Get Department Detail
- **GET** `/api/departments/{departmentId}`
- **Response Behavior**:
  - `200 | status: 1`: Returns DepartmentDTO.
  - `400 | status: 4`: Department is not found.
  - `500 | status: 0`: Internal server error.

##### 4. Deactivate Department
- **DELETE** `/api/departments/{departmentId}`
- Sets status to `INACTIVE`.
- **Response Behavior**:
  - `200 | status: 1`: Department is deactivated successfully.
  - `400 | status: 4`: Department is not found.
  - `500 | status: 0`: Internal server error.

##### 5. Get Department List
- **GET** `/api/departments`
- Query Params: `page` (default 0), `size` (default 10, max 100), `name` (filter partial match).
- **Response Behavior**:
  - `200 | status: 1`: Returns PageDTO of DepartmentDTO.
  - `400 | status: 2`: Invalid paging parameters.
  - `500 | status: 0`: Internal server error.

### 2.1.3 Database Structure (`Departments` Table)

| Field Name | Type | Max Len | Mandatory | Entity Type | Description |
| --- | --- | --- | --- | --- | --- |
| department_id | Identity | NA | Yes | long | Primary Key |
| name | Nvarchar | 100 | Yes | String | Unique |
| location | Nvarchar | 200 | No | String | |
| manager_name | Nvarchar | 100 | No | String | |
| established_date | Date | NA | No | Date | |
| status | Nvarchar | 10 | Yes | String | ACTIVE, INACTIVE |

---

## 2.2 Employee Service

| Field | Value |
| --- | --- |
| **Project Name** | **<StudentID>EmployeeService** |
| **Requirements** | Develop service with OpenFeign client to invoke DepartmentService on port 8081 |

### 2.2.1 Configuration for application.properties

| **#** | **Items** | Value |
| --- | --- | --- |
| 1 | spring.datasource.password | sa |
| 2 | spring.datasource.username | sa |
| 3 | spring.datasource.url | jdbc:sqlserver://localhost:1433;databaseName=MSS301_2026_PE;encrypt=false; |
| 4 | server.port | 8082 |
| 5 | department.service.url | http://localhost:8081 |

### 2.2.2 Service Specification

#### 2.2.2.1 Data Transfer Objects (DTOs)

**EmployeeDTO**

| **#** | **Attribute name** | **Type** | **Constraints** |
| --- | --- | --- | --- |
| 1 | employeeId | long | Auto generated |
| 2 | fullName | String | Required, max 100 |
| 3 | email | String | Required, valid email format, max 100 |
| 4 | salary | int | Required |
| 5 | phone | String | Max 11 |
| 6 | departmentId | long | Required (Foreign Key) |
| 7 | status | String | ACTIVE or INACTIVE |

**EmployeeResponseDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | employeeId | long | |
| 2 | fullName | String | |
| 3 | email | String | |
| 4 | salary | int | |
| 5 | phone | String | |
| 6 | status | String | |
| 7 | department | DepartmentDTO | Fetched via OpenFeign from DepartmentService |

**EmployeeListDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | pageSize | int | |
| 2 | pageNo | int | |
| 3 | totalPages | int | |
| 4 | first | boolean | |
| 5 | last | boolean | |
| 6 | employees | List<EmployeeResponseDTO> | |

#### 2.2.2.2 API Endpoints

**Controller Class**: `<StudentID>EmployeeController`

##### 1. Create Employee
- **POST** `/api/employees`
- Validates `departmentId` exists via OpenFeign `DepartmentClient.getDepartmentDetail(departmentId)`.
- **Response Behavior**:
  - `201 | status: 1`: Employee created successfully.
  - `400 | status: 2`: Data validation failed.
  - `400 | status: 4`: Department Id is not found.
  - `500 | status: 0`: Internal server error.

##### 2. Update Employee
- **PUT** `/api/employees/{employeeId}`
- **Response Behavior**:
  - `200 | status: 1`: Employee updated successfully.
  - `400 | status: 2`: Data validation failed.
  - `400 | status: 4`: Employee Id is not found.
  - `500 | status: 0`: Internal server error.

##### 3. Get Employee Detail
- **GET** `/api/employees/{employeeId}`
- Fetches Employee and calls `DepartmentClient` to attach nested `DepartmentDTO` in `EmployeeResponseDTO`.
- **Response Behavior**:
  - `200 | status: 1`: Returns EmployeeResponseDTO.
  - `400 | status: 4`: Employee is not found.
  - `500 | status: 0`: Internal server error.

##### 4. Deactivate Employee
- **DELETE** `/api/employees/{employeeId}`
- Sets status to `INACTIVE`.
- **Response Behavior**:
  - `200 | status: 1`: Employee is deactivated successfully.
  - `400 | status: 4`: Employee is not found.
  - `500 | status: 0`: Internal server error.

##### 5. Get Employee List
- **GET** `/api/employees`
- Query Params: `page` (default 0), `size` (default 10, max 100), `name` (filter partial match on fullName).
- **Response Behavior**:
  - `200 | status: 1`: Returns EmployeeListDTO.
  - `400 | status: 2`: Data validation failed.
  - `500 | status: 0`: Internal server error.

### 2.2.3 Database Structure (`Employees` Table)

| Field Name | Type | Max Len | Mandatory | Entity Type | Description |
| --- | --- | --- | --- | --- | --- |
| employee_id | Identity | NA | Yes | long | Primary Key |
| full_name | Nvarchar | 100 | Yes | String | |
| email | Nvarchar | 100 | Yes | String | |
| salary | int | NA | Yes | int | |
| phone | Nvarchar | 11 | No | String | |
| department_id | int | NA | Yes | long | Foreign Key |
| status | Nvarchar | 10 | Yes | String | ACTIVE, INACTIVE |

---

## 2.3 Company Gateway

| Field | Value |
| --- | --- |
| **Project Name** | **<StudentID>CompanyGateway** |
| **Port** | `8080` |
| **Routing Rules** | Route `/api/departments/**` -> `http://localhost:8081`<br>Route `/api/employees/**` -> `http://localhost:8082` |
| **CORS** | Allow all origin patterns (`*`), all methods (`*`), all headers (`*`) |

---

# 3 Common Convention & Rules Summary
- Status `1`: Success
- Status `2`: Data Validation Failed (bad request / missing field / format error)
- Status `3`: Duplicated Key (e.g. duplicate department name)
- Status `4`: Not Found (department / employee ID not found)
- Status `0`: Internal Server Error

--- End of Practice Exam 1 ---
