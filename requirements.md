# Article-sys
*The article system.*

We want to create a spring backend with a Postgres database (with docker compose)

## The backend should have the following persistence models:
- Article:
  - Author
  - Text (markdown or just plain text)
  - Tags
  - Access right required to read (user, reviewer, staff, admin)
  - Creation date
  - Last modified date
  - Comments

- Tag:
  - Name
  - Type (news, educational, gossip, etc)

- Comment:
  - Author
  - Text
  - Creation date
  - Last modified date

- Access rights:
  - User
  - reviewer
  - staff
  - admin

- StatisticsEvent
  - Type (article read, article downloaded, comment posted, search query)
  - Value (article id, query text, etc)

## The backend should have the following features:
- Article CRUD (w/ endpoint)
- Tag CRUD (w/ endpoint)
- Comment CRUD (w/ endpoint)
- User CRUD (w/ endpoint)
- Statistic events should be created automatically via the respective services
- There will be no auth for now
- There should be support for full text search! This is important, and should support Norwegian.
- We can expect low to moderate traffic (no more than 100 000 articles, and no more than 100 requests a second at most, but normally 5 requests a second)
- Auto swagger documentation
- Generate a TS client for the frontend automatically

I am not good at Spring and have little experience with Spring, the persistence APIs, or full text search,
so it's really important that we have readability and maintainability and simplicity as priority when creating code.
And we always want to do it the most popular and idiomatic way.

