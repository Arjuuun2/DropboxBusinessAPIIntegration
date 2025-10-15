# Dropbox Business API Integration


No secrets are stored in this repository. The OAuth 2.0 access token is provided at runtime via an environment variable.

## Prerequisites
- JDK 11+ (17 or 21 recommended)
- A Dropbox Business (Team) app (Team Data Access) with scopes: `team_info.read`, `members.read`, `events.read`
- An OAuth 2.0 access token generated via Postman

## How to run
1. Clone or download this repository.
2. Obtain an OAuth token using Postman as shown in the assignment document.
3. Provide the token to the program (choose one):
   - Environment variable
     - Windows (Run Config -> Environment variables):
       - `DROPBOX_ACCESS_TOKEN=sl....`

4. Compile & run:
   javac src/DropboxApiExample.java
   java -cp src DropboxApiExample

Expected output:

HTTP Status: 200
Response Body: { "name": "...", "team_id": "...", ... }


## Notes
- The sample uses `/2/team/get_info`, which expects no request body or the literal `null`.
- To call other endpoints:
  - List members: `POST https://api.dropboxapi.com/2/team/members/list` with body `{"limit": 10}`
  - Sign-in events (audit): `POST https://api.dropboxapi.com/2/team_log/get_events` with body `{"limit": 20}` requires to enable `events.read` on our dropbox app.
