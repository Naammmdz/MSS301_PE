# 1 Practical Exam for 2026 Spring – Practice Exam 2 (Store & Product)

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

1. **Store Service** (Port 8081)
2. **Product Service** (Port 8082)
3. **Storey Gateway** (Port 8080)

---

## 2.1 Store Service

| Field | Value |
| --- | --- |
| **Project Name** | **<StudentID>StoreService** |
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

**StoreDTO**

| **#** | **Attribute name** | **Type** | **Constraints / Validation** |
| --- | --- | --- | --- |
| 1 | storeId | long | Auto generated |
| 2 | name | String | Required for Create, max 100 characters |
| 3 | address | String | Max 200 characters |
| 4 | manager | String | Max 100 characters |
| 5 | phone | String | Max 11 characters |
| 6 | openingDate | java.util.Date | Pattern: `dd/MM/yyyy` |
| 7 | status | String | `ACTIVE` or `INACTIVE` |

**PageDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | size | int | Page size |
| 2 | page | int | Page index (0-indexed) |
| 3 | totalPages | int | Total pages |
| 4 | totalElements | long | Total elements |
| 5 | first | boolean | True if current page is first |
| 6 | last | boolean | True if current page is last |
| 7 | content | Object | List of StoreDTO |

#### 2.1.2.2 API Endpoints

**Controller Class**: `<StudentID>StoreController`

##### 1. Create Store
- **POST** `/api/stores`
- **Response Behavior**:
  - `201 | status: 1`: Store created successfully.
  - `400 | status: 2`: Data validation failed (missing name, length > 100).
  - `400 | status: 3`: Name is duplicated.
  - `500 | status: 0`: Internal server error.

##### 2. Update Store
- **PUT** `/api/stores/{storeId}`
- **Response Behavior**:
  - `200 | status: 1`: Store updated successfully.
  - `400 | status: 2`: Data validation failed.
  - `400 | status: 4`: Store Id is not found.
  - `500 | status: 0`: Internal server error.

##### 3. Get Store Detail
- **GET** `/api/stores/{storeId}`
- **Response Behavior**:
  - `200 | status: 1`: Returns StoreDTO.
  - `400 | status: 4`: Store is not found.
  - `500 | status: 0`: Internal server error.

##### 4. Deactivate Store
- **DELETE** `/api/stores/{storeId}`
- Sets status to `INACTIVE`.
- **Response Behavior**:
  - `200 | status: 1`: Store is deactivated successfully.
  - `400 | status: 4`: Store is not found.
  - `500 | status: 0`: Internal server error.

##### 5. Get Store List
- **GET** `/api/stores`
- Query Params: `page` (default 0), `size` (default 10, max 100), `name` (filter partial match), `manager` (filter partial match).
- **Response Behavior**:
  - `200 | status: 1`: Returns PageDTO of StoreDTO.
  - `400 | status: 2`: Invalid paging parameters.
  - `500 | status: 0`: Internal server error.

### 2.1.3 Database Structure (`Stores` Table)

| Field Name | Type | Max Len | Mandatory | Entity Type | Description |
| --- | --- | --- | --- | --- | --- |
| store_id | Identity | NA | Yes | long | Primary Key |
| name | Nvarchar | 100 | Yes | String | Unique |
| address | Nvarchar | 200 | No | String | |
| manager_name | Nvarchar | 100 | No | String | |
| phone | Nvarchar | 11 | No | String | |
| opening_date | Date | NA | No | Date | |
| status | Nvarchar | 10 | Yes | String | ACTIVE, INACTIVE |

---

## 2.2 Product Service

| Field | Value |
| --- | --- |
| **Project Name** | **<StudentID>ProductService** |
| **Requirements** | Develop service with OpenFeign client to invoke StoreService on port 8081 |

### 2.2.1 Configuration for application.properties

| **#** | **Items** | Value |
| --- | --- | --- |
| 1 | spring.datasource.password | sa |
| 2 | spring.datasource.username | sa |
| 3 | spring.datasource.url | jdbc:sqlserver://localhost:1433;databaseName=MSS301_2026_PE;encrypt=false; |
| 4 | server.port | 8082 |
| 5 | store.service.url | http://localhost:8081 |

### 2.2.2 Service Specification

#### 2.2.2.1 Data Transfer Objects (DTOs)

**ProductDTO**

| **#** | **Attribute name** | **Type** | **Constraints** |
| --- | --- | --- | --- |
| 1 | productId | long | Auto generated |
| 2 | name | String | Required, max 100 |
| 3 | price | int | Required |
| 4 | description | String | Max 500 |
| 5 | storeId | long | Required (Foreign Key) |
| 6 | status | String | ACTIVE or INACTIVE |

**ProductResponseDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | productId | long | |
| 2 | name | String | |
| 3 | price | int | |
| 4 | description | String | |
| 5 | status | String | |
| 6 | store | StoreDTO | Fetched via OpenFeign from StoreService |

**ProductListDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | pageSize | int | |
| 2 | pageNo | int | |
| 3 | totalPages | int | |
| 4 | first | boolean | |
| 5 | last | boolean | |
| 6 | products | List<ProductResponseDTO> | |

#### 2.2.2.2 API Endpoints

**Controller Class**: `<StudentID>ProductController`

##### 1. Create Product
- **POST** `/api/products`
- Validates `storeId` exists via OpenFeign `StoreClient.getStoreDetail(storeId)`.
- **Response Behavior**:
  - `201 | status: 1`: Product created successfully.
  - `400 | status: 2`: Data validation failed.
  - `400 | status: 4`: Store Id is not found.
  - `500 | status: 0`: Internal server error.

##### 2. Update Product
- **PUT** `/api/products/{productId}`
- **Response Behavior**:
  - `200 | status: 1`: Product updated successfully.
  - `400 | status: 2`: Data validation failed.
  - `400 | status: 4`: Product Id is not found.
  - `500 | status: 0`: Internal server error.

##### 3. Get Product Detail
- **GET** `/api/products/{productId}`
- Fetches Product and calls `StoreClient` to attach nested `StoreDTO` in `ProductResponseDTO`.
- **Response Behavior**:
  - `200 | status: 1`: Returns ProductResponseDTO.
  - `400 | status: 4`: Product is not found.
  - `500 | status: 0`: Internal server error.

##### 4. Deactivate Product
- **DELETE** `/api/products/{productId}`
- Sets status to `INACTIVE`.
- **Response Behavior**:
  - `200 | status: 1`: Product is deactivated successfully.
  - `400 | status: 4`: Product is not found.
  - `500 | status: 0`: Internal server error.

##### 5. Get Product List
- **GET** `/api/products`
- Query Params: `page` (default 0), `size` (default 10, max 100), `name` (filter partial match).
- **Response Behavior**:
  - `200 | status: 1`: Returns ProductListDTO.
  - `400 | status: 2`: Data validation failed.
  - `500 | status: 0`: Internal server error.

### 2.2.3 Database Structure (`Products` Table)

| Field Name | Type | Max Len | Mandatory | Entity Type | Description |
| --- | --- | --- | --- | --- | --- |
| product_id | Identity | NA | Yes | long | Primary Key |
| name | Nvarchar | 100 | Yes | String | |
| price | int | NA | Yes | int | |
| description | Nvarchar | 500 | No | String | |
| store_id | int | NA | Yes | long | Foreign Key |
| status | Nvarchar | 10 | Yes | String | ACTIVE, INACTIVE |

---

## 2.3 Storey Gateway

| Field | Value |
| --- | --- |
| **Project Name** | **<StudentID>StoreyGateway** |
| **Port** | `8080` |
| **Routing Rules** | Route `/api/stores/**` -> `http://localhost:8081`<br>Route `/api/products/**` -> `http://localhost:8082` |
| **CORS** | Allow all origin patterns (`*`), all methods (`*`), all headers (`*`) |

---

# 3 Common Convention & Rules Summary
- Status `1`: Success
- Status `2`: Data Validation Failed
- Status `3`: Duplicated Key
- Status `4`: Not Found
- Status `0`: Internal Server Error

--- End of Practice Exam 2 ---
