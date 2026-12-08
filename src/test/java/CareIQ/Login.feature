Feature: Care IQ Login Functionality

  @careiq @Login
  Scenario Outline: User test the login page
    Given the user verify the login page loaded successfully
    When the user clicks to verify the continue with Hospital SSO/Okta button enable
    When the user enter valid email "<email>"
    And the user enters valid password "<password>"
    And the user clicks sign in to clinic console
    Then user verify the dashboard displayed "<status>"

    Examples:
      | email                            | password     | status |
      | test.hospitaladmin1@careiq.local | Password123! | valid  |

  @careiq @forgotpasswd
  Scenario Outline: User verify the forgot password field
    Given the user is on login page
    When the user clicks the forgot password button
    And the user verify the forgor password page navigated
    And the user enters valid email "<email>"
    And the user select verification Delivery method
    And the user clicks Send Password Reset button
    And the user navigated two step verification page
    And the user enters valid OTP "<otp>"
    And the user enters creats new password "<password>"
    And the user verify the password updated "<email>"
    Then the user clicks submit button in the login field "<password>"

    Examples:
      | email                            | password     | otp    |
      | test.hospitaladmin1@careiq.local | Password123! | 767898 |

  @careiq @clinicconfig
  Scenario Outline: User verify the clinic configuration
    Given the user is on dashboard
    When the user clicks admin button
    And the user clicsk the clinic configuration button
    And the user verify the clinic profile page displayed
    And the user enters facility name "<name>"
    And the user enters NPI number and taxonomy code "<code>" , "<taxonomy>"
    And the user select the facility clasification

    Examples:
      | name              | code       | taxonomy    |
      | Omega Health Care | 1827162789 | 89768967899 |

  @careiq @Geography
  Scenario Outline: User verify the operatin geography and clinic hours
    Given the user is on operating geography and clinic hours field
    When the user is enters clinic address "<address>", "<city>", "<address>", "<zipcode>"
    And the user select the time zone option in the master operating timezone
    And the user enters time period in the In-person clinic hours field
    And the user select the extended Telehealth Hours Enabled checkbox

    Examples:
      | address           | city    | state      | zipcode |
      | 214, north street | Chennai | Tamil Nadu | 600119  |

  @careiq @leadership
  Scenario Outline: User verify the primary clinic leadership and compliance contact
    Given the user is on clinic leadership and compliance contact field
    When the user enters medical director name "<director>"
    And the user enters institutional email "<email>"
    And the user enters escalation line "<mobile>"
    And the user select the TCPA checkbox
    And the user clicks the save draft button
    Then the user clicks the continue button

    Examples:
      | director      | email             | mobile     |
      | Pablo Escobar | pabloes@gmail.com | 8978674534 |

  @careiq @department
  Scenario: User verify the department and doctors field
    Given the user is on the department and doctors field
    When the user add a departments
    And the user clicks the add another doctor button

  @careiq @newdoctor
  Scenario Outline: User creates a new attending doctor
    Given the user is on the add another doctor field
    When the user enters valid doctor name "<name>"
    And the user enters valid 10 digit NPI number "<npinum>"
    And the user select department in the department dropdown
    And the user enters valid email "<email>"
    And select the working hours in the working schedule dropdown
    Then clicks the save to roster button

    Examples:
      | name     | npinum     | email              |
      | Muthuraj | 1817161817 | muthuraj@gmail.com |

  @careiq @importdata
  Scenario: User verify the Import data and configure consent field
    Given the user is on Import Data and Configure Consent page
    When the user checks the consent toggle buttons
    And the user verify the import appointment history fields
    And the user clicks the continue to review and launch button
    Then user verify review clinic field and clicks the confirm launch button to complete the clinic configuration

  @careiq @doctor
  Scenario: User verify the Doctor module
    Given the user is on the doctor field
    When the user verify the doctors list displayed in the docotrs module
    And the user clicks one of the doctor in the list
    And the user verify the doctors details displayed when user clicks the doctor name
    And the user checks the Weekly hours, leave & Blocks, and slot templetes in the doctor detail field
    And the user clicks to change the saturday toggle button closed to bookable
    And the user clicks the save schedule button
    Then verify the schedule saved popup displayed on the top right corner of the page

  @careiq @patient
  Scenario Outline: User Register a new patient
    Given the user is on patient module
    When the user verify the MRN number auto generated
    And the user enters National Health ID "<ID>"
    And the user enters Legal Name "<name>"
    And the user enters Date of birth
    And the user enter Blood Group then select gender "<bloodgroup>"
    And the user fill the contact informations "<Primarynum>" , "<alternatenum>" , "<email>" , "<address>" , "<city>" , "<zipcode>"
    And select preferred language
    Then clicks save and Book appointment button

    Examples:
      | ID            | name  | bloodgroup | Primarynum | alternatenum | email            | address                       | city    | zipcode |
      | MNX2345785678 | Brain | AB+        | 9443409066 | 9089785678   | domnic@gmail.com | 2nd, Main road, Devaraj nagar | Chennai | 600119  |

  @careiq @duplicatepatient
  Scenario Outline: User register a duplicate patient using same mobile number
    Given the user is on the patient module
    When the user register same mobile number "<Id>" , "<name>" , "<bloodgroup>" , "<primarynumber>" , "<alternatenumber>" , "<email>" , "<address>" , "<city>" , "<zipcode>"
    And the user verify duplicate patient warning popup window
    Then user verify the merge option exists

    Examples:
      | Id           | name     | bloodgroup | primarynumber | alternatenumber | email           | address           | city  | zipcode |
      | MXC453657889 | Gokul JR | 0+         | 9443409966    | 7689096578      | gokul@gmail.com | 214, North Street | Salam | 602010  |

  @careiq @appointment
  Scenario: User verify the Appointment module
    Given the user is on Appointment module
    When the user checks the grid view and roster table button is enable
    And the user checks the All suites and attendence risk dropdown works
    And the user verify the providers field
    And the user verify the calender
    And the user attendence risk table

  @careiq @newappointment
  Scenario Outline: User verify the New Appointment module
    Given the user is on New Appointment page
    When the user select doctor
    And the user select available slot
    And the user select date
    And the user select patient
    And the user select encounter type
    And the user select appointment details
    And the user select visit category
    And the user select booking chanel
    And the user the select automated communication check box
    Then clicks the confirm and book appointment button

  @careiq @audit
  Scenario:
User verify the settings module 

    Given the user is on Audit&Compliance module
    When the user verify the Audit&complianc ledger page displayed
    Then verify the all the details in Audit page

  @careiq @users
  Scenario: User verify the users&roles module
    Given the user is on users&roles page
    When the user verify the users details
    Then the user verify the roles & permission details
