# Part B

1. In Sighting, make the fields private or protected and add getters. Then answer in ANSWERS.md: what did
   `private` buy you that Python's `_sightings` naming convention did not?

Java's access modifiers gain me defensive code where developers don't have to follow convention. The field are truly private or protected

2. FieldNotebook must compose its list, not inherit it. Then write two sentences on what would go wrong if
   FieldNotebook extends ArrayList<Sighting>. Be specific, name a method that would become available and
   should not be.

This will make flexibility of the FieldNotebook class diminished due to inheritance hierarchies. This doesn't pass the IS-A test. 
remove the addALl method would become available breaking the object contract of a fieldNotebook as Sightings could be arbitrairily added
or removed.

3. Add a describeAll() method to FieldNotebook that loops over List<Sighting> calling describe(). One call
   site, three different outputs. In ANSWERS.md, name the mechanism that makes that work and explain where
   the decision is made (compile time or run time?).

This is compile time as java statically types during compile.This is an example of composition and delegation.

4. Add a second implementer of Describable that is not a Sighting — e.g. a WeatherNote. Add it to
   describeAll()'s handling without

We should have programmed to the Descriable interface for all things in FieldNotebook. By not doing this we have coupled the fieldNotebook to Sightings, and made it difficult 
to add the WeatherNoteas another observable.


5. Where it is (class and method)

Class -> TreeSighting 
method -> constructor 

6. What breaks when the program grows: be concrete, invent a plausible new requirement

If we needed to start recording the diameter of every tree, I would have to add a new variable and change the constructor and 
the describe() method so the program could store and display the new diameter measurement.

7. Your guess at how you would fix it, in plain English, no pattern names required

I would try to organize the tree measurements together so that I wouldn't have to keep adding more 
and more separate pieces to the constructor.