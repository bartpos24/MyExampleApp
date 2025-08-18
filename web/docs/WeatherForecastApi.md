# WeatherForecastApi

All URIs are relative to *http://localhost*

Method | HTTP request | Description
------------- | ------------- | -------------
[**getWeatherForecast**](WeatherForecastApi.md#getWeatherForecast) | **GET** /WeatherForecast | 


<a id="getWeatherForecast"></a>
# **getWeatherForecast**
> kotlin.collections.List&lt;WeatherForecast&gt; getWeatherForecast()



### Example
```kotlin
// Import classes:
//import org.openapitools.client.infrastructure.*
//import com.example.web.model.*

val apiInstance = WeatherForecastApi()
try {
    val result : kotlin.collections.List<WeatherForecast> = apiInstance.getWeatherForecast()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling WeatherForecastApi#getWeatherForecast")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling WeatherForecastApi#getWeatherForecast")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

**kotlin.collections.List&lt;WeatherForecast&gt;**

### Authorization


Configure Bearer:
    ApiClient.apiKey["Authorization"] = ""
    ApiClient.apiKeyPrefix["Authorization"] = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

