# LoginApi

All URIs are relative to *http://localhost*

Method | HTTP request | Description
------------- | ------------- | -------------
[**apiLoginLoginPost**](LoginApi.md#apiLoginLoginPost) | **POST** /api/Login/Login | 
[**apiLoginRegisterPost**](LoginApi.md#apiLoginRegisterPost) | **POST** /api/Login/Register | 


<a id="apiLoginLoginPost"></a>
# **apiLoginLoginPost**
> TokenResponse apiLoginLoginPost(loginModel)



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = LoginApi()
val loginModel : LoginModel =  // LoginModel | 
try {
    val result : TokenResponse = apiInstance.apiLoginLoginPost(loginModel)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LoginApi#apiLoginLoginPost")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LoginApi#apiLoginLoginPost")
    e.printStackTrace()
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **loginModel** | **LoginModel**|  | [optional]

### Return type

**TokenResponse**

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="apiLoginRegisterPost"></a>
# **apiLoginRegisterPost**
> apiLoginRegisterPost(registerModel)



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = LoginApi()
val registerModel : RegisterModel =  // RegisterModel | 
try {
    apiInstance.apiLoginRegisterPost(registerModel)
} catch (e: ClientException) {
    println("4xx response calling LoginApi#apiLoginRegisterPost")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LoginApi#apiLoginRegisterPost")
    e.printStackTrace()
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **registerModel** | **RegisterModel**|  | [optional]

### Return type

null (empty response body)

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

