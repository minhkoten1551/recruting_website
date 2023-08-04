1. Create a Firebase project and enable Firebase Storage. Ref: [File upload with Spring Boot Firebase](https://medium.com/teamarimac/file-upload-and-download-with-spring-boot-firebase-af068bc62614)
2. Generate a service account key and download the json file. Ref: [Add Firebase to your Server](https://firebase.google.com/docs/admin/setup#:~:text=To%20authenticate%20a%20service%20account,confirm%20by%20clicking%20Generate%20Key.)
3. Add necessary dependencies to pom.xml.

```xml
    <dependency>
      <groupId>com.google.firebase</groupId>
      <artifactId>firebase-admin</artifactId>
      <version>8.1.0</version>
    </dependency>

    <!-- https://mvnrepository.com/artifact/com.google.cloud/google-cloud-storage -->
    <dependency>
      <groupId>com.google.cloud</groupId>
      <artifactId>google-cloud-storage</artifactId>
      <version>2.22.2</version>
    </dependency>

    <!-- https://mvnrepository.com/artifact/com.google.guava/guava -->
    <dependency>
      <groupId>com.google.guava</groupId>
      <artifactId>guava</artifactId>
      <version>32.0.1-jre</version>
    </dependency>
```

4. Change the JSON name and place in `src/main/resources/firebase-private-key.json`.
5. Add the following properties to `application.yml` file.

```yml
firebase:
  bucket-name: <your-bucket-name>
  private-key-path: src/main/resources/<your-file-name>.json
```
Go to Firebase Console -> Storage -> Files. 
The folder name is something like this: `gs://recruitmentmanagement-7db22.appspot.com/`.
The bucket name is: `recruitmentmanagement-7db22.appspot.com`

