# ProductApi

All URIs are relative to *http://localhost*

Method | HTTP request | Description
------------- | ------------- | -------------
[**apiProductAddProductPost**](ProductApi.md#apiProductAddProductPost) | **POST** /api/Product/AddProduct | 
[**apiProductGetAllProductsGet**](ProductApi.md#apiProductGetAllProductsGet) | **GET** /api/Product/GetAllProducts | 
[**apiProductGetAllProductsTestOpenApiGenerateGet**](ProductApi.md#apiProductGetAllProductsTestOpenApiGenerateGet) | **GET** /api/Product/GetAllProductsTestOpenApiGenerate | 
[**apiProductGetProductByBarcodeGet**](ProductApi.md#apiProductGetProductByBarcodeGet) | **GET** /api/Product/GetProductByBarcode | 
[**apiProductGetProductFromOpenFoodFactsGet**](ProductApi.md#apiProductGetProductFromOpenFoodFactsGet) | **GET** /api/Product/GetProductFromOpenFoodFacts | 
[**apiProductInitProductFromCSVPost**](ProductApi.md#apiProductInitProductFromCSVPost) | **POST** /api/Product/InitProductFromCSV | 
[**apiProductTestApiDirectlyGet**](ProductApi.md#apiProductTestApiDirectlyGet) | **GET** /api/Product/TestApiDirectly | 


<a id="apiProductAddProductPost"></a>
# **apiProductAddProductPost**
> apiProductAddProductPost(product)



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = ProductApi()
val product : Product =  // Product | 
try {
    apiInstance.apiProductAddProductPost(product)
} catch (e: ClientException) {
    println("4xx response calling ProductApi#apiProductAddProductPost")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductApi#apiProductAddProductPost")
    e.printStackTrace()
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **product** | **Product**|  | [optional]

### Return type

null (empty response body)

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

<a id="apiProductGetAllProductsGet"></a>
# **apiProductGetAllProductsGet**
> apiProductGetAllProductsGet()



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = ProductApi()
try {
    apiInstance.apiProductGetAllProductsGet()
} catch (e: ClientException) {
    println("4xx response calling ProductApi#apiProductGetAllProductsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductApi#apiProductGetAllProductsGet")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

<a id="apiProductGetAllProductsTestOpenApiGenerateGet"></a>
# **apiProductGetAllProductsTestOpenApiGenerateGet**
> apiProductGetAllProductsTestOpenApiGenerateGet()



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = ProductApi()
try {
    apiInstance.apiProductGetAllProductsTestOpenApiGenerateGet()
} catch (e: ClientException) {
    println("4xx response calling ProductApi#apiProductGetAllProductsTestOpenApiGenerateGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductApi#apiProductGetAllProductsTestOpenApiGenerateGet")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

<a id="apiProductGetProductByBarcodeGet"></a>
# **apiProductGetProductByBarcodeGet**
> apiProductGetProductByBarcodeGet(barcode)



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = ProductApi()
val barcode : kotlin.String = barcode_example // kotlin.String | 
try {
    apiInstance.apiProductGetProductByBarcodeGet(barcode)
} catch (e: ClientException) {
    println("4xx response calling ProductApi#apiProductGetProductByBarcodeGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductApi#apiProductGetProductByBarcodeGet")
    e.printStackTrace()
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **barcode** | **kotlin.String**|  | [optional]

### Return type

null (empty response body)

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

<a id="apiProductGetProductFromOpenFoodFactsGet"></a>
# **apiProductGetProductFromOpenFoodFactsGet**
> Product apiProductGetProductFromOpenFoodFactsGet(barcode)



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = ProductApi()
val barcode : kotlin.String = barcode_example // kotlin.String | 
try {
    val result : Product = apiInstance.apiProductGetProductFromOpenFoodFactsGet(barcode)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProductApi#apiProductGetProductFromOpenFoodFactsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductApi#apiProductGetProductFromOpenFoodFactsGet")
    e.printStackTrace()
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **barcode** | **kotlin.String**|  | [optional]

### Return type

**Product**

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="apiProductInitProductFromCSVPost"></a>
# **apiProductInitProductFromCSVPost**
> apiProductInitProductFromCSVPost()



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = ProductApi()
try {
    apiInstance.apiProductInitProductFromCSVPost()
} catch (e: ClientException) {
    println("4xx response calling ProductApi#apiProductInitProductFromCSVPost")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductApi#apiProductInitProductFromCSVPost")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

<a id="apiProductTestApiDirectlyGet"></a>
# **apiProductTestApiDirectlyGet**
> apiProductTestApiDirectlyGet()



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = ProductApi()
try {
    apiInstance.apiProductTestApiDirectlyGet()
} catch (e: ClientException) {
    println("4xx response calling ProductApi#apiProductTestApiDirectlyGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductApi#apiProductTestApiDirectlyGet")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

