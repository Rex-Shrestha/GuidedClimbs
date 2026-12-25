# Guided Mountain Climbs: AE2 Report

## 1. Domain model

### Problems in the starter code

- There was only one `User` class. Somebody was staff if their username was "admin", so there could only be one member of staff. Several methods repeated this check.
- The leader of a climb was a `String`, not a `ClimbLeader`. You could not get the leader's email or experience from a climb, and editing a leader's name did not update their climbs.
- There was no `Booking` class. Each `User` had a list of climbs instead.
- Climbs had no date, so the system could not tell if a climb had already taken place.

### My classes and relationships

- **User, Tourist and Staff:** `Tourist` and `Staff` inherit the username, password and name from `User`. The system can check the type of user, and there can be many staff.
- **Climb and ClimbLeader:** a climb has 0..1 leaders, because a new climb may not have one yet. One leader can lead many climbs.
- **Booking:** a tourist can book many climbs, and a climb can have many tourists. Each `Booking` links one tourist to one climb, so it can be cancelled without changing either of them.
- **Review:** each review is by one tourist about one climb. Tourists can write many reviews, and a climb can have none or many.
- **ClimbSystem:** this represents the whole system, like `University` in the module notes.

## 2. Use cases


Booking a climb and viewing its reviews extend searching, because they are optional. Cancelling and reviewing extend viewing bookings for the same reason.

The use case texts led to these rules:

- A tourist cannot book the same climb twice.
- A climb can only be reviewed after its date has passed. A climb today can be reviewed from tomorrow.
- A leader with hard experience can also lead moderate and easy climbs. A leader with only easy experience cannot lead a hard climb.
- Approved reviews are shown by mountain, so tourists looking at a future climb can read reviews of earlier climbs there.

## 3. Classes discovered during the design

The domain model only has classes from the real world. Some steps in the use cases and sequence diagrams did not fit any of them, so I added:

- **DAO interfaces** (`UserDao`, `ClimbDao`, `ClimbLeaderDao`, `BookingDao`, `ReviewDao`) to read and save data. This keeps database code out of `ClimbSystem`.
- **LoginSystem** to handle logging in, which is a separate job from climbs and bookings.
- **UserFactory** to create a `Tourist` or a `Staff` object.
- **Observer and Observable** to tell the GUI when the user has changed.

## 4. Separation of concerns, coupling and cohesion

In the starter, `ClimbSystem` stored the data, showed the menu, read the input and printed the results. Most of it would need rewriting to work with a GUI.

My design has three parts:

- The GUI shows information and passes on what the user chose.
- `ClimbSystem` contains the rules.
- The DAOs read and save data.

The GUI never sends a message to a DAO, as the sequence diagrams show.

**Low coupling:** `ClimbSystem` only uses the DAO interfaces, so it does not know about Exposed or SQLite. To change the database I would write new DAO classes, and `ClimbSystem` and the GUI would stay the same.

**High cohesion:** each class has one job and uses its own data. For example, a `Climb` knows if it is completed, and a `ClimbLeader` knows which climbs they can lead.

## 5. Class diagram and design patterns


The class diagram differs from the domain model in two places. A `Review` stores the reviewer's name and mountain name as text, and a `Booking` stores the user's ID. The system does not need the whole objects to show them.

- **Facade:** `ClimbSystem` gives the GUI one simple class to use. Booking needs several checks and two DAOs, but the GUI only calls `bookClimb()`.
- **Factory:** `UserFactory` creates a `Tourist` or `Staff` object depending on the role. A new type of user could be added in one place.
- **Observer:** `LoginSystem` notifies its observers when somebody logs in or out, and the GUI changes screen. `LoginSystem` knows nothing about the GUI, so coupling stays low.
- **Singleton:** each database table, such as `Climbs`, is a Kotlin `object`, because there should only be one of each.

## 6. Changes to the starter code

**a) Login.** The starter kept the users in a list in the code. I moved them to the SQLite database, where `is_staff` decides whether the system creates a `Tourist` or a `Staff` object. A login screen replaces the console menu. I also had to correct `mainClass` in `desktopApp/build.gradle.kts`, because it named a package that does not exist.