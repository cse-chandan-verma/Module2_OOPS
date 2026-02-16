sealed class SoftwareEngineer permits SoftwareDeveloper, SoftwareTester{

}

//sealed : To give access to limited derived/Sub class 
//permits : which classes are allowed to inherits the properties of base/Super class
//final : To make the class final so no other class will have access to inherit the properties from child