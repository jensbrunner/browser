\# Browser History



A small Java practice project implementing browser history navigation.



The project models a browser session where users can visit pages, move backward through the history, move forward again, and clear forward history when visiting a new page after going back.



\## Features



\* Visit new pages

\* Move backward by a given number of steps

\* Move forward by a given number of steps

\* Track the current page

\* Clear forward history after visiting a new page

\* Validate invalid input such as blank URLs or negative step counts

\* Unit tests with JUnit 5



\## Implementation



The browser history is implemented using a doubly linked list.



Each visited page is stored as a node with references to the previous and next page. The `BrowserHistory` class keeps track of the current node and updates it when visiting new pages or navigating backward and forward.



\## Tech stack



\* Java

\* Maven

\* JUnit 5



\## Project structure



```text

src/

&#x20; main/java/ch/jens/browser/

&#x20;   BrowserHistory.java

&#x20;   Node.java



&#x20; test/java/ch/jens/browser/

&#x20;   BrowserHistoryTest.java

```



\## Running the tests



From the project root:



```bash

mvn test

```



On Windows CMD:



```cmd

mvn test

```



\## What this project demonstrates



This project was built as Java practice around:



\* object-oriented modelling

\* linked data structures

\* stateful navigation logic

\* input validation

\* edge-case handling

\* unit testing with JUnit



