
Feature: end to end ecommece project

Background:
   Given user set base uri
   
 
   Scenarios: create admin account 
       Given user add content type header
       And user add "adminAccount" payload from json file 
       When user select post request to create account  
       Then user get validatable response 
       And user verify status code should be 201 
       And user verify status line contains "OK"
       And user verify responsetime  should be less than 4000 milliseconds
       And user verify email value should not be null
       And user verify password value should not be null
       And user verify role value should not be null
       And user verify response content type header
       And user generate logs 
