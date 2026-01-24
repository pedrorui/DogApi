# Dogs API Task

## Background

We have a simple set of tables which holds all the dogs registered with a police force,
this has some prescribed fields which may or may not be required and some fields which are enumerated values.

We need a fully functional RESTful API to interact with this data.

## Requirements

* No Authorisation is required
* RESTful API Standards
    * Consumes/Produces `application/json`
    * `POST /` to create an entity
    * `GET /` to list all entities
    * `GET /{id}` to get a single entity
    * `PUT /{id}` to update an entity
    * `DELETE /{id}` to delete an entity
    * Pagination
* Preferably Micronaut framework, but Spring is acceptable
* Try using mapstruct (https://mapstruct.org) to help with boilerplate for mapping entity <-> dto objects
* Nothing should be deleted from the database for audit purposes
* List endpoint should by default NOT return deleted entities
* All endpoints must sit under `/api/dogs`
* RESTful API to allow interaction with the dogs table
    * `GET /api/dogs/dogs` should list all the dogs in the database
* Any other RESTful APIs required to handle any variable enumerated values
* The dogs list endpoint should accept a `filter={}` query parameter which allows simple searching on
    * name
    * breed
    * supplier

## DataModel

A dog has the following attributes:

* Name
* Breed
* Supplier
    * the breeder or kennels it came from
    * we may get more than 1 dog from the same supplier
* Badge Id
* Gender
* Birth Date
* Date Acquired
* Current Status
    * Currently possible values are In Training, In Service, Retired, Left
* Leaving Date
* Leaving Reason
    * Currently possible reasons are Transferred, Retired (Put Down), KIA, Rejected, Retired (Re-housed), Died
* Kennelling Characteristic
    * Characteristics which are important to know while the dog is in its kennel


# How-to to and comments

**Guide**

To use the demo app, do the following:

1. On the docker folder change the ROOT_FOLDER environment variable to match the folder where it's located.
2. Create a `database` folder for Postgres to save the db.
3. Build the solution with ./gradlew build and run docker compose up.

**Caveats**

* The micronaut application uses a PostgreSQL database and H2 for testing.
* The test coverage is low
  * There is a limitation when dealing with the one to many relationship for Kennelling Characteristic, the update is not fully implemented because of a mismatch between Postgres and H2 using the `ON CONFLICT`
