# OOPS

Java Class and Objects
Java is an object-oriented programming language. The core concept of the object-oriented approach is to break complex problems into smaller objects.
An object is any entity that has a state and behavior.

Java Class
A class is a blueprint for the object. Before we create an object, we first need to define the class.

We can think of the class as a sketch (prototype) of a house. It contains all the details about the floors, doors, windows, etc. Based on these descriptions we build the house. House is the object.

Since many houses can be made from the same description, we can create many objects from a class.

Why is the main method static? What if it was not static?
If we don’t make the main method static, it means the JVM would have to create an instance (object) of the class to call it. But since the program starts running from the main method, the JVM has no object to start with yet. This is why the main method cannot be non-static — the JVM has no way to create an object before calling the "starting method."
