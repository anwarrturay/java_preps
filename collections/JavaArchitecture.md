# The JVM is divided into 3 major subsystem which are
- Class Loader Subsystem
- Runtime Data Areas
- Execution Engine

# A. CLASS LOADER SUBSYSTEM
# responsible for loading compiled .class bytecode into the JVM.
- Loading: The JVM locates and loads the class bytecode.
- Linking: 
- Initialization

# B. RUNTIME DATA AREAS includes Heap & Stack Memory and Method Area.
# Are the memory areas the JVM uses while executing java applications.

# METHOD AREA
# Stores class-level information including.
- Class metadata.
- Method information.
- Runtime constant pools.
- Field information.
- Method and constructor information.

In the JVM Hotspot implementation the class metadata is normally stored in a native memory called the metaspace.


# C. Execution Engine
# The Execution Engine is responsible for executing the bytecode loaded into the JVM.
# It has three important components to understand.
- Interpreter: The Interpreter reads and executes bytecode instructions.
- Just-In-Time Compiler (JIT): The JIT compiler improves execution performance by compiling frequently executed bytecode into native machine code.Imagine a method that gets called thousands of times.

Instead of continually interpreting its bytecode, the JVM can compile frequently executed code into native instructions that the processor can execute directly.

This process is called Just-In-Time compilation.
- Garbage Collector: The Garbage Collector automatically reclaims Heap memory occupied by objects that are no longer reachable. 
