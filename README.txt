OOP Practice 3 - Inheritance, Composition, Aggregation
Student: Daryn, SE-2605


PART 1. COMPARISON TABLE

+----------------+-------------------------+-------------------------+-------------------------+
| Criteria       | Inheritance             | Composition             | Aggregation             |
+----------------+-------------------------+-------------------------+-------------------------+
| Relationship   | is-a                    | is-part-of (A owns B)   | has-a (A uses B)        |
+----------------+-------------------------+-------------------------+-------------------------+
| My example     | Student is a Person     | Processor is a part     | Group has Students      |
|                |                         | of a Laptop             |                         |
+----------------+-------------------------+-------------------------+-------------------------+
| How it looks   | class Student           | final field, object is  | field, object is        |
| in Java        | extends Person          | created inside the      | created outside and     |
|                |                         | owner's constructor     | passed to a method      |
+----------------+-------------------------+-------------------------+-------------------------+
| Lifetime       | One object: Student     | Processor lives only    | Student exists before   |
|                | already contains the    | together with its       | the group and stays     |
|                | Person part             | Laptop                  | after leaving it        |
+----------------+-------------------------+-------------------------+-------------------------+
| Coupling       | Strong: changes in the  | Medium: the owner       | Weak: both classes      |
|                | superclass affect all   | creates the part        | can be used separately  |
|                | subclasses              | itself                  |                         |
+----------------+-------------------------+-------------------------+-------------------------+
| Access to the  | public and protected    | Only public methods     | Only public methods     |
| other class    | members                 | (from another package)  | (from another package)  |
+----------------+-------------------------+-------------------------+-------------------------+
| Can it change  | No, superclass is fixed | No, the field is final  | Yes, students can be    |
| at runtime?    | in the code             |                         | added and removed       |
+----------------+-------------------------+-------------------------+-------------------------+
| How many?      | Only one direct         | Any number of parts     | Any number of objects   |
|                | superclass in Java      |                         |                         |
+----------------+-------------------------+-------------------------+-------------------------+
| When to use    | Subclass is a special   | The object can't exist  | Objects are connected   |
|                | version of superclass   | without this part       | but independent         |
+----------------+-------------------------+-------------------------+-------------------------+


PART 2. CODE

src/Person.java, src/Student.java     - inheritance
src/Processor.java, src/Laptop.java   - composition
src/Group.java (uses Student)         - aggregation
src/Main.java                         - runs all three examples

How to run:
  javac -d out src/*.java
  java -cp out Main
