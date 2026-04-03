# URL Shortener Service

A backend service built using Spring Boot that generates short URLs for
long links and redirects users to the original URL. The system supports
expiration handling and follows a clean layered architecture.

------------------------------------------------------------------------

## Features

-   Generate short URLs for long links
-   Redirect to original URL using short link
-   Expiration support for links
-   RESTful API design
-   Database persistence using Spring Data JPA
-   Efficient hashing using Murmur3

------------------------------------------------------------------------

## Tech Stack

-   Java 17+
-   Spring Boot
-   Spring Web
-   Spring Data JPA
-   Hibernate
-   MySQL / H2
-   Apache Commons Lang
-   Google Guava

------------------------------------------------------------------------

## API Endpoints

### Generate Short URL

**POST** `/generate`

#### Request

``` json
{
  "originalUrl": "https://example.com"
}
```

#### Response

``` json
{
  "originalUrl": "https://example.com",
  "shortLink": "abc123",
  "expirationDate": "2026-04-03T18:30:00"
}
```

------------------------------------------------------------------------

### Redirect to Original URL

**GET** `/{shortLink}`

-   Redirects to original URL if valid
-   Returns error if expired or not found

------------------------------------------------------------------------

## How It Works

1.  Accepts a long URL via API\
2.  Generates a unique short link using hashing\
3.  Stores data with expiration time\
4.  Redirects user when short link is accessed

------------------------------------------------------------------------

## Error Handling

``` json
{
  "status": "400",
  "error": "URL does not exist or it might have expired"
}
```

------------------------------------------------------------------------

## Setup Instructions

``` bash
git clone https://github.com/your-username/url-shortener.git
cd url-shortener
mvn spring-boot:run
```

------------------------------------------------------------------------

## Future Enhancements

-   JWT Authentication
-   Click analytics
-   Custom short URLs
-   Redis caching
-   Rate limiting
-   Microservices architecture

------------------------------------------------------------------------

## Author

Sandeep Rao
