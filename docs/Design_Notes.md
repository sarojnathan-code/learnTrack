I have used ArrayList instead of Arrays to use ArrayList built-in functions and also because we dont know the size of the array initially so this is more efficient in terms of memory. 


I have used static member variables studentIdCounter, courseIdCounter, enrollmentCounter in IDGenerator class, because we need to maintain id in global level instead of instance level, we dont need duplicate values of ID if called from different instance. I increment and get these values using static methods: getNextStudentId, getNextCourseId, getNextCourseId.

I have used inheritance in Person class. Person is the parent class with id, firstName, lastName. It is inherited by child classes: Student and Trainer, they have their own member variable like emailId, batch, these attributes are specific to Student. 




