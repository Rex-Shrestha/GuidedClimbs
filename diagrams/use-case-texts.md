# Use case texts: Guided Mountain Climbs

## 1. Log in (task a)

**Actor:** Tourist or admin staff  
**Starting point:** None

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the user opens the application. | - |
| 2 | - | The GUI prompts the user for their username and password. |
| 3 | The user enters their username and password. | - |
| 4 | - | The `LoginSystem` asks the `UserDao` to find the user with that username. |
| 5 | - | The `UserFactory` creates a `Tourist` or `Staff` object, depending on the role stored in the database. |
| 6 | - | The `User` object checks that the password is correct. |
| 7 | - | The `LoginSystem` stores the current user and notifies its `Observer`. |
| 8 | - | The GUI shows the tourist screen or the admin staff screen. |

**Alternative courses of action**

- **Step 4:** There is no user with that username. The GUI tells the user that their login details are incorrect.
- **Step 6:** The password is wrong. The GUI tells the user that their login details are incorrect.

## 2. Log out

**Actor:** Tourist or admin staff  
**Starting point:** The user is logged in

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the user selects to log out. | - |
| 2 | - | The `LoginSystem` removes the current user and notifies its `Observer`. |
| 3 | - | The GUI shows the login screen. |

## 3. Search for climbs by difficulty (task b)

**Actor:** Tourist  
**Starting point:** The tourist is logged in

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the tourist selects to find a climb. | - |
| 2 | - | The GUI prompts the tourist for a difficulty, using a drop-down list. |
| 3 | The tourist chooses a difficulty. | - |
| 4 | - | The `ClimbSystem` asks the `ClimbDao` for the `Climb` objects with that difficulty. |
| 5 | - | The `ClimbLeaderDao` finds the `ClimbLeader` for each `Climb`. |
| 6 | - | The `ClimbSystem` removes any `Climb` which is already completed. Each `Climb` checks its own date. |
| 7 | - | The GUI displays the mountain name, distance, elevation and leader of each climb. |

**Alternative courses of action**

- **Step 4:** There are no climbs with that difficulty. The GUI tells the tourist that no climbs were found.
- **Step 5:** The climb has no leader yet. The GUI displays "none yet" for the leader.

## 4. Book a climb (task c)

**Actor:** Tourist  
**Starting point:** The tourist has searched for climbs

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the tourist selects to book one of the climbs found. | - |
| 2 | - | The `Climb` object checks that it is not already completed. |
| 3 | - | The `ClimbSystem` uses the `BookingDao` to check that the tourist has not already booked this `Climb`. |
| 4 | - | The `BookingDao` saves a new booking for the current `Tourist` and the selected `Climb`. |
| 5 | - | The GUI confirms that the climb is booked. |

**Alternative courses of action**

- **Step 2:** The climb is already completed. The GUI tells the tourist that it was not booked.
- **Step 3:** The tourist has already booked this climb. The GUI tells the tourist that it was not booked.

## 5. View my bookings (task d)

**Actor:** Tourist  
**Starting point:** The tourist is logged in

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the tourist selects to view their bookings. | - |
| 2 | - | The `ClimbSystem` asks the `BookingDao` for the `Booking` objects of the current `Tourist`. |
| 3 | - | The `ClimbDao` finds the `Climb` for each `Booking`, and the `ClimbLeaderDao` finds its `ClimbLeader`. |
| 4 | - | The `ClimbSystem` checks whether each `Climb` is completed. |
| 5 | - | The GUI displays the bookings. Completed climbs can be reviewed, and other bookings can be cancelled. |

**Alternative courses of action**

- **Step 2:** The tourist has no bookings. The GUI displays an empty list.

## 6. Cancel a booking (task d)

**Actor:** Tourist  
**Starting point:** The tourist is viewing their bookings

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the tourist selects to cancel one of their bookings. | - |
| 2 | - | The `ClimbSystem` checks that the `Booking` belongs to the current `Tourist`, and that its `Climb` is not completed. |
| 3 | - | The `BookingDao` deletes the `Booking`. |
| 4 | - | The GUI displays the updated bookings. |

**Alternative courses of action**

- **Step 2:** The booking belongs to another tourist, or the climb is completed. The booking is not deleted.

## 7. Leave a review (task e)

**Actor:** Tourist  
**Starting point:** The tourist is viewing their bookings, and one of the climbs is completed

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the tourist enters a review of a completed climb. | - |
| 2 | - | The `ClimbSystem` uses the `BookingDao` to check that the tourist booked this `Climb`. |
| 3 | - | The `Climb` object checks that its date has passed. |
| 4 | - | The `ClimbSystem` checks that the review is not blank. |
| 5 | - | The `ReviewDao` saves the review as unapproved. |
| 6 | - | The GUI confirms that the review has been sent to be checked. |

**Alternative courses of action**

- **Step 2:** The tourist did not book this climb. The review is not saved.
- **Step 3:** The climb has not taken place yet. The review is not saved.
- **Step 4:** The review is blank. The GUI asks the tourist to enter some text.

## 8. Register a climb leader (task f)

**Actor:** Admin staff  
**Starting point:** The admin staff member is logged in

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the admin staff member selects to add a climb leader. | - |
| 2 | - | The GUI prompts for the name, email address and experience level. |
| 3 | The admin staff member enters the details. | - |
| 4 | - | The `ClimbSystem` checks that the name is not blank and the email address is valid. |
| 5 | - | The `ClimbLeaderDao` saves the new climb leader. |
| 6 | - | The GUI confirms that the climb leader is saved. |

**Alternative courses of action**

- **Step 4:** The name is blank or the email address is invalid. The GUI asks for a name and a valid email address.

## 9. Edit a climb leader (task g)

**Actor:** Admin staff  
**Starting point:** The admin staff member is logged in

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the admin staff member selects to view the climb leaders. | - |
| 2 | - | The `ClimbSystem` asks the `ClimbLeaderDao` for all the `ClimbLeader` objects, and the GUI displays them. |
| 3 | The admin staff member selects a leader to edit. | - |
| 4 | - | The GUI displays the details of that `ClimbLeader` in text fields. |
| 5 | The admin staff member changes the details. | - |
| 6 | - | The `ClimbSystem` checks that the name is not blank and the email address is valid. |
| 7 | - | The `ClimbSystem` changes the details of the `ClimbLeader`, and the `ClimbLeaderDao` saves them. |
| 8 | - | The GUI confirms that the climb leader is saved. |

**Alternative courses of action**

- **Step 6:** The name is blank or the email address is invalid. The leader is not changed, and the GUI asks for a name and a valid email address.

## 10. View unapproved reviews and approve a review (task h)

**Actor:** Admin staff  
**Starting point:** The admin staff member is logged in

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the admin staff member selects to approve reviews. | - |
| 2 | - | The `ClimbSystem` asks the `ReviewDao` for the unapproved `Review` objects. |
| 3 | - | The GUI displays the unapproved reviews. |
| 4 | The admin staff member selects a review to approve. | - |
| 5 | - | The `ClimbSystem` checks that the current user is a `Staff` object. |
| 6 | - | The `Review` object is marked as approved, and the `ReviewDao` saves the change. |
| 7 | - | The GUI displays the remaining unapproved reviews. |

**Alternative courses of action**

- **Step 2:** There are no unapproved reviews. The GUI displays that there are 0 reviews to approve.
- **Step 5:** The current user is not a staff member. The review is not approved.

## 11. View approved reviews of a climb (task h)

**Actor:** Tourist  
**Starting point:** The tourist has searched for climbs

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the tourist selects to view the reviews of one of the climbs found. | - |
| 2 | - | The `ClimbSystem` asks the `ReviewDao` for the approved `Review` objects. |
| 3 | - | The `ClimbSystem` keeps the reviews of the same mountain as the selected `Climb`. |
| 4 | - | The GUI displays the reviews. |

**Alternative courses of action**

- **Step 3:** There are no approved reviews of that mountain. The GUI displays that there are 0 reviews.

## 12. Assign a leader to a climb (task i)

**Actor:** Admin staff  
**Starting point:** The admin staff member is logged in

| Step | Actor action | System response |
|---|---|---|
| 1 | The use case begins when the admin staff member selects to assign leaders. | - |
| 2 | - | The `ClimbSystem` asks the `ClimbDao` for all the `Climb` objects, and removes any which are completed. |
| 3 | - | The `ClimbSystem` finds the suitable leaders for each `Climb`. Each `ClimbLeader` checks whether it has enough experience. |
| 4 | - | The GUI displays the climbs, each with a drop-down list of suitable leaders. |
| 5 | The admin staff member chooses a leader for a climb. | - |
| 6 | - | The `ClimbLeader` object checks again that it has enough experience to lead the `Climb`. |
| 7 | - | The `ClimbSystem` sets the leader of the `Climb`, and the `ClimbDao` saves it. |
| 8 | - | The GUI displays the updated climbs. |

**Alternative courses of action**

- **Step 3:** No leaders have enough experience. The drop-down list for that climb is empty.
- **Step 6:** The leader does not have enough experience. The climb is not changed.
