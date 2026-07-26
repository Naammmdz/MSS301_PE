# 1 Practical Exam for 2026 Spring – Sample

| **Subject Code** | MSS301 |
| --- | --- |
| **Subject Name** | Microservices với Spring Cloud |
| **Time** | 85 minutes |
| **Exam Type** | PE Practical Exam |

**Note**

a) Allow student to connect to Internet within **10 minutes** when setting up project at the beginning examination

b) Student can only use resources in local computer

# 2 Exam Requirements

Develop the following Microservices in Spring Boot, Spring Cloud and related libraries

1. Restaurant Service

2. Food Services

3. Foody Gateway

## 2.1 Restaurant Service

| Field | Value |
| --- | --- |
| **Project Name** | **&lt;StudentID&gt;RestaurantService** |
| **Requirements** | Develop the following services according to the specification on Spring Boot 3.5.11 MVC, OpenFeign, Spring JPA, MS SQL Server |

### 2.1.1 Configuration for application.properties

The following configuration must be followed to run RESTful API application

| **#** | **Items** | Value |
| --- | --- | --- |
| 1 | spring.datasource.password | sa |
| 2 | spring.datasource.username | sa |
| 3 | spring.datasource.url | jdbc:sqlserver://localhost:1433;databaseName=MSS301_2026_PE;encrypt=false; |
| 4 | server.port | 8081 |
| 5 | Context path is default |   |
| 6 | Database name | MSS301_2026_PE |

### 2.1.2 Service Specification

#### 2.1.2.1 Data Transfer Objects (DTOs)

**ApiResponse**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | status | int |   |
| 2 | message | String |   |
| 3 | data | Object | Contain data object can be null or a single object or a list of object |

**RestaurantDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | restaurantId | long |   |
| 2 | name | String |   |
| 3 | owner | String |   |
| 4 | priceFrom | int |   |
| 5 | priceTo | int |   |
| 6 | phone | String |   |
| 7 | address | String |   |
| 8 | openDate | java.util.Date |   |
| 9 | status | String |   |

**PageDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | size | int |   |
| 2 | page | int |   |
| 3 | totalPages | int |   |
| 4 | totalElements | long |   |
| 5 | first | boolean | True if the current page is the first page |
| 6 | last | boolean | True if the current page is the last page |
| 7 | content | Object | It is a List&lt;RestaurantDTO&gt; |

**Data Structure sample:**

- ApiResponse: { "status": 1, "message": "Successful", "data": {JSON} }

- RestaurantDTO: { "restaurantId": 1, "name": "BBQ Hoa Lac", "owner": "ABC Company", "priceFrom": 2000, "priceTo": 3000, "phone": "2418282882", "address": "Hoa Lac Park", "openDate": "20/05/2025", "status": "ACTIVE" }

- PageDTO: {"size": 10, "page": 0, "totalPages": 10, "totalElements": 10, "first": true, "last": false, "content": {}}

#### 2.1.2.2 API Endpoints

| Field | Value |
| --- | --- |
| **Controller Class** | **&lt;StudentID&gt; RestaurantController** |

##### 1. Create Restaurant

| Method | Endpoint | Description |
| --- | --- | --- |
| **POST** | **/api/restaurants** | *Create a new Restaurant in the system* |

Request Body: RestaurantDTO with no Restaurant Id

Creates a new Restaurant with the provided details. All required fields must be present and valid.

**Response Behavior: ApiResponseDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **201** | **1** | Restaurant created successfully. Returns the created RestaurantDTO object in ApiResponseDTO. |
| **400** | **2** | Data validation failed (missing required fields, invalid values …). No data returned. |
| **400** | **3** | Name is duplicated. No data returned. |
| **500** | **0** | Internal server error. Failed to restaurant. No data returned. |

##### 2. Update Restaurant

| Method | Endpoint | Description |
| --- | --- | --- |
| **PUT** | **/api/restaurants/{restaurantId}** | *Update a Restaurant in the system by input Restaurant Id* |

Path Parameter: restaurantId (long) — The unique identifier of the Restaurant to update.

Request Body: RestaurantDTO

Partially updates a Restaurant. Only provided fields are updated; omitted fields retain their current values.

**Response Behavior: ApiResponseDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **200** | **1** | Restaurant updated successfully. Returns the updated RestaurantDTO object in ApiResponseDTO. |
| **400** | **2** | Data validation failed (missing required fields, invalid values …). No data returned. |
| **400** | **4** | Restaurant Id is not found. No data returned. |
| **500** | **0** | Internal server error. Failed to update restaurant. No data returned. |

##### 3. Get Restaurant Detail

| Method | Endpoint | Description |
| --- | --- | --- |
| **GET** | **/api/restaurants/{restaurantId}** | *Get detail an Restaurant in the system by input Restaurant Id* |

Path Parameter: restaurantId (long) — The unique identifier of the Restaurant to get.

Request Body: None

**Response Behavior: ApiResponseDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **200** | **1** | Returns the RestaurantDTO object in ApiResponseDTO. |
| **400** | **4** | Department is not found. No data returned. |
| **500** | **0** | Internal server error. Failed to create restaurant. No data returned. |

##### 4. Deactivate Restaurant

| Method | Endpoint | Description |
| --- | --- | --- |
| **DELETE** | **/api/restaurants/{restaurantId}** | *Deactivate an Restaurant in the system by input Restaurant Id* |

Path Parameter: restaurantId (long) — The unique identifier of the Restaurant to deactivate.

Sets the Restaurant status to INACTIVE

Request Body: None

**Response Behavior: ApiResponseDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **200** | **1** | Restaurant is deactivated successfully. No data returned. |
| **400** | **4** | Restaurant is not found. No data returned. |
| **500** | **0** | Internal server error. Failed to create restaurant. No data returned. |

##### 5. Get Restaurant List

| Method | Endpoint | Description |
| --- | --- | --- |
| **GET** | **/api/restaurants** | *Get a list of restaurants in the system by input Restaurant name and status* |

**Query Parameters:**

| **Parameter** | **Type** | **Required** | **Description** |
| --- | --- | --- | --- |
| page | *Integer* | No | Page number (default: 0) |
| size | *Integer* | No | Page size (default: 10, max: 100) |
| name | *String* | No | Filter by name (partial match) |
| ownerName | *String* | No | Filter by ownerName name (partial match) |

**Response Behavior: ApiResponseDTO, PageDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **200** | **1** | Returns the list of PageDTO object contain a list of RestaurantDTO in ApiResponseDTO. |
| **400** | **2** | Data validation failed. No data returned. |
| **500** | **0** | Internal server error. Failed to create restaurant. No data returned. |

##### 6. Get Categories List

| Method | Endpoint | Description |
| --- | --- | --- |
| **GET** | **/api/categories** | *Get a list of categories in the system* |

**Query Parameters:**

| **Parameter** | **Type** | **Required** | **Description** |
| --- | --- | --- | --- |
| page | *Integer* | No | Page number (default: 0) |
| size | *Integer* | No | Page size (default: 10, max: 100) |

**Response Behavior: ApiResponseDTO, PageDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **200** | **1** | Returns the list of PageDTO object contain a list of CategoryDTO in ApiResponseDTO. |
| **400** | **2** | Data validation failed. No data returned. |
| **500** | **0** | Internal server error. Failed to create restaurant. No data returned. |

### 2.1.3 Database Structure

| Field | Value |
| --- | --- |
| **Table Name** | **Restaurants** |

| **#** | **Field Name** | **Type** | **Max Len** | **Mandatory** | **Type of Entity Attribute** | **Description** |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | restaurant_id | Identity | NA | Yes | long | Auto increase |
| 2 | name | Nvarchar | 50 | Yes | String |   |
| 3 | address | Nvarchar | 100 |   | String |   |
| 4 | open_date | Date |   |   |   |   |
| 5 | category_id | int |   | Yes |   |   |
| 6 | price_from | int |   |   | long |   |
| 7 | price_to | int |   |   |   |   |
| 8 | phone | Nvarchar | 11 |   | String |   |
| 9 | owner_name | Nvarchar | 100 |   | String |   |
| 10 | status | Nvarchar | 10 |   | String | ACTIVE, INACTIVE |

| Field | Value |
| --- | --- |
| **Table Name** | **Category** |

| **#** | **Field Name** | **Type** | **Max Len** | **Mandatory** | **Type of Entity Attribute** | **Description** |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | category_id | Identity |   | Yes | long | Auto increase |
| 2 | name | Nvarchar | 100 | Yes | String | Unique |

## 2.2 Food Service

| Field | Value |
| --- | --- |
| **Project Name** | **&lt;StudentID&gt;FoodService** |
| **Requirements** | Develop the services on Spring Boot 3.5.11 MVC, OpenFeign, Spring JPA, MS SQL Server |

### 2.2.1 Configuration for application.properties

The following configuration can be followed to run RESTful API application

| **#** | **Items** | Value |
| --- | --- | --- |
| 1 | spring.datasource.password | sa |
| 2 | spring.datasource.username | sa |
| 3 | spring.datasource.url | jdbc:sqlserver://localhost:1433;databaseName=MSS301_2026_PE;encrypt=false; |
| 4 | server.port | 8082 |
| 5 | Context path is default |   |
| 6 | Database name | MSS301_2026_PE |

### 2.2.2 Service Specification

#### 2.2.2.1 Data Transfer Objects (DTOs)

**ApiResponse**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
|   | Same structure with ApiResponse in Restaurant Service project |   |   |

**FoodDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | foodId | long |   |
| 2 | name | String |   |
| 4 | price | int |   |
| 6 | ingredients | String |   |
| 7 | restaurantId | long |   |
| 8 | status | String |   |

**FoodResponseDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | foodId | long |   |
| 2 | name | String |   |
| 4 | price | int |   |
| 6 | ingredients | String |   |
| 7 | restaurant | RestaurantDTO | See RestaurantDTO in Restaurant Service section for more detail |

**FoodListDTO**

| **#** | **Attribute name** | **Type** | **Description** |
| --- | --- | --- | --- |
| 1 | pageSize | int |   |
| 2 | pageNo | int |   |
| 3 | totalPages | int |   |
| 4 | first | boolean | True if the current page is the first page |
| 5 | last | boolean | True if the current page is the last page |
| 6 | foods | List&lt;FoodResponseDTO&gt; |   |

#### 2.2.2.2 API Endpoints

| Field | Value |
| --- | --- |
| **Controller Class** | **&lt;StudentID&gt; FoodController** |

##### 1. Create Food

| Method | Endpoint | Description |
| --- | --- | --- |
| **POST** | **/api/foods** | *Create a new Food in the system* |

Request Body: FoodDTO

Creates a new Food with the provided details. All required fields must be present and valid.

**Response Behavior: ApiResponseDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **201** | **1** | Food created successfully. Returns the created FoodDTO object in ApiResponseDTO. |
| **400** | **2** | Data validation failed (missing required fields, invalid values …). No data returned. |
| **400** | **4** | Department ID is not found. No data returned. |
| **500** | **0** | Internal server error. Failed to create food. No data returned. |

##### 2. Update Food

| Method | Endpoint | Description |
| --- | --- | --- |
| **PUT** | **/api/foods/{foodId}** | *Update an Food in the system by input Food Id* |

Path Parameter: foodId (long) — The unique identifier of the Food to update.

Request Body: FoodDTO

Partially updates an Food. Only provided fields are updated; omitted fields retain their current values.

**Response Behavior: ApiResponseDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **200** | **1** | Food updated successfully. Returns the created FoodDTO object in ApiResponseDTO. |
| **400** | **2** | Data validation failed (missing required fields, invalid values …). No data returned. |
| **400** | **4** | Food Id is not found. No data returned. |
| **500** | **0** | Internal server error. Failed to create food. No data returned. |

##### 3. Get Food Detail

| Method | Endpoint | Description |
| --- | --- | --- |
| **GET** | **/api/foods/{foodId}** | *Get detail an Food in the system by input Food Id* |

Path Parameter: foodId (long) — The unique identifier of the Food to get.

Request Body: None

**Response Behavior: ApiResponseDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **200** | **1** | Returns the FoodDTO object in ApiResponseDTO. |
| **400** | **4** | Department is not found. No data returned. |
| **500** | **0** | Internal server error. Failed to create food. No data returned. |

##### 4. Deactivate Food

| Method | Endpoint | Description |
| --- | --- | --- |
| **DELETE** | **/api/foods/{foodId}** | *Deactivate an Food in the system by input Food Id* |

Path Parameter: foodId (long) — The unique identifier of the Food to deactivate.

Sets the Food status to INACTIVE

Request Body: None

**Response Behavior: ApiResponseDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **200** | **1** | Food is deactivated successfully. No data returned. |
| **400** | **4** | Food is not found. No data returned. |
| **500** | **0** | Internal server error. Failed to create food. No data returned. |

##### 5. Get Food List

| Method | Endpoint | Description |
| --- | --- | --- |
| **GET** | **/api/foods** | *Get a list of foods in the system by input Food name and status* |

**Query Parameters:**

| **Parameter** | **Type** | **Required** | **Description** |
| --- | --- | --- | --- |
| page | *Integer* | No | Page number (default: 0) |
| size | *Integer* | No | Page size (default: 10, max: 100) |
| name | *String* | No | Filter by name (partial match) |
| ingredients | *String* | No | Filter by ingredients (partial match) |

**Response Behavior: ApiResponseDTO, PageDTO**

| **HTTP Code** | **Status** | **Description** |
| --- | --- | --- |
| **200** | **1** | Returns the list of FoodDTO objects in PageDTO object in ApiResponseDTO. |
| **400** | **2** | Data validation failed. No data returned. |
| **500** | **0** | Internal server error. Failed to create food. No data returned. |

### 2.2.3 Database Structure

| Field | Value |
| --- | --- |
| **Table Name** | **Foods** |

| **#** | **Name** | **Type** | **Max Len** | **Mandatory** | **Type of Entity Attribute** | **Description** |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | food_id | Identity |   | Yes | long | Auto generated |
| 2 | name | Nvarchar | 100 | Yes | String |   |
| 3 | price | int |   | Yes | int |   |
| 4 | ingredients | Nvarchar | 500 | Yes | String |   |
| 5 | restaurant_id | int |   | Yes | long | Foreign key |
| 6 | status | Nvarchar |   | Yes | String | ACTIVE,INACTIVE |

## 2.3 Foody Gateway

| Field | Value |
| --- | --- |
| **Project Name** | **&lt;StudentID&gt;FoodyGateway** |
| **Requirements** | 1. Develop the gateway on Spring Boot 3.5.11 MVC, Spring Cloud Gateway 2025 OpenFeign, Spring JPA, MS SQL Server<br>2. The gateway must provide a single point for service client connecting to microservices (RestaurantService, FoodService)<br>3. Configure CORS to make sure the gateway accept connections from all hosts |

### 2.3.1 Configuration for application.properties

The following configuration can be followed to run Gateway application

| **#** | **Items** | Value |
| --- | --- | --- |
| 1 | server.port | 8080 |
| 2 | Context path is default |   |

## 2.4 Common Convention & Rules

| **Code** | **Description** |
| --- | --- |
| **R01** | The input data of the service operation must be validated based on the constraints (mandatory, max length, format…) defined for columns and tables in database |
| **R02** | All API requests and responses use JSON format (Content-Type: application/json) |
| **R03** | Pagination uses page (0-indexed) and size query parameters |
| **R04** | Timestamps follow ISO 8601 format (YYYY-MM-DDThh:mm:ssZ, e.g., 2026-03-14T10:00:00Z) |

## 2.5 Project structure requirements

| **#** | **Requirement** | **Package / Note** |
| --- | --- | --- |
| 1 | The project must be Spring Boot with "jar" package type run on JDK 21 in IntelliJ format and the name must following convention |   |
| 2 | User MS SQL Server Driver enclosed with Spring Boot Project in IntelliJ for MS SQL Server 2016 or later for the project |   |
| 3 | The application must follow the MVC & Layer structural pattern. The package of java code must construct as the following<br>fu.&lt;studentId&gt;.&lt;servicename&gt;.entity<br>fu.&lt;studentId&gt;.&lt;servicename&gt;.repository<br>fu.&lt;studentId&gt;.&lt;servicename&gt;.service<br>fu.&lt;studentId&gt;.&lt;servicename&gt;.service.impl<br>fu.&lt;studentId&gt;.&lt;servicename&gt;.controller<br>fu.&lt;studentId&gt;.&lt;servicename&gt;.dto<br>fu.&lt;studentId&gt;.&lt;servicename&gt;.config<br>fu.&lt;studentId&gt;.&lt;servicename&gt;.common | Contain entity classes<br>Contain Repository Interface classes<br>Contain service Interface classes<br>Contain service implementation classes<br>Contain controller classes<br>Contain data transfer objects<br>Contain configuration classes<br>Contain common classes |
|   | **Note: **Please replace &lt;studentId&gt; by your id in lower case, &lt;servicename&gt; by restaurant, food, or gateway |   |
| 4 | Class name and class attributes must be named according to requirements of the application |   |
| 5 | Please zip the project folder and then submit the zip file to EOS<br>**Note: **Follow the submit guideline in the enclosed document when submit your project |   |

| # | Requirement | Package / Note |
| --- | --- | --- |
| 6 | Table name & Field name in database must follow the defined table in below section. If not follow, the result will not be graded |   |

# 3 Grading Policies

The following items are mandatory requirements. If one of item is violated, your result will be graded zero.

*(Các mục sau là các yêu cầu bắt buộc phải tuân thủ. Nếu bài làm vi phạm một trong các mục sau, bài làm sẽ bị chấm điểm 0)*

| **#** | **Item** |
| --- | --- |
| 1 | The requirements noted in the following sections:<br>- 2.5 Project structure requirements<br>- Configuration for application.properties for the projects |

# 4 PE Submit Guideline

Note that the project sources must be zipped before submitting to EOS. Please follow the following steps to zip project sources

Step 1: Go to folder contain the project

Step 2: Right click on the **project folder name** and then select "send to"→ "Compressed (zipped) folder"

*— End of Practical Exam Sample Document (MSS301 – 2026 Spring) —*
