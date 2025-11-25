# Java Mockito Learning Project

A comprehensive Java project to learn and practice **Unit Testing** with **JUnit 5** and **Mockito** through hands-on exercises.

## 🎯 Learn by Doing!

This is an **interactive learning project** where you write tests yourself and learn unit testing from scratch!

### 🚀 **START HERE** → Open `README-START-HERE.md`

## 📚 What You'll Learn

- **Unit Testing Fundamentals** - What, why, and how to test
- **JUnit 5** - Modern testing framework for Java
- **Mockito** - Mocking framework for isolating dependencies
- **Best Practices** - Industry-standard testing patterns
- **TDD Basics** - Test-Driven Development concepts

## 📂 Learning Resources

| File | Purpose | When to Use |
|------|---------|-------------|
| **README-START-HERE.md** | 🎬 Quick start guide | **START HERE!** |
| **UNIT-TESTING-GUIDE.md** | 📖 Complete step-by-step tutorial | Your main learning resource |
| **PROGRESS.md** | 📊 Track your progress | Check off tests as you complete them |
| **SOLUTIONS.md** | 💡 Reference solutions | When stuck (try hard first!) |

## 🎓 Learning Approach

This project uses a **learn-by-doing** methodology:

1. ✅ **Templates Provided** - Test files with TODOs and hints
2. ✅ **Step-by-Step Guide** - Clear instructions for each concept
3. ✅ **Immediate Feedback** - Run tests and see results
4. ✅ **Solutions Available** - Reference when needed
5. ✅ **Practice Exercises** - Reinforce what you learned

## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Quick Start (3 Steps!)

1. **Read** `README-START-HERE.md` 
2. **Open** `UNIT-TESTING-GUIDE.md`
3. **Write** your first test in `EmailServiceTest.java`

### Run Your Tests
```bash
# Run all tests
mvn test

# Run specific test file
mvn test -Dtest=EmailServiceTest
mvn test -Dtest=UserServiceTest
```

## 📂 Project Structure

```
java-mokito-test-framework/
├── README-START-HERE.md          ← 🎬 START HERE!
├── UNIT-TESTING-GUIDE.md         ← 📖 Your main guide
├── PROGRESS.md                   ← 📊 Track your progress
├── SOLUTIONS.md                  ← 💡 Solutions (use wisely!)
│
├── src/
│   ├── main/java/                ← Code you'll test
│   │   └── com/example/
│   │       ├── model/User.java
│   │       ├── repository/UserRepository.java
│   │       └── service/
│   │           ├── UserService.java
│   │           └── EmailService.java
│   │
│   └── test/java/                ← Your tests go here!
│       └── com/example/service/
│           ├── EmailServiceTest.java      ← Step 2: Start here
│           └── UserServiceTest.java       ← Steps 3-14: Then this
│
└── pom.xml
```

## 📖 Learning Path

### Phase 1: Understanding Basics (Step 1-2)
- What is unit testing?
- AAA pattern (Arrange, Act, Assert)
- Writing simple tests without mocks
- **File:** `EmailServiceTest.java`

### Phase 2: Introduction to Mocking (Steps 3-5)
- What are mocks and why use them?
- `@Mock` and `@InjectMocks` annotations
- `when().thenReturn()` for stubbing
- Testing with Optional returns
- **File:** `UserServiceTest.java`

### Phase 3: Testing Collections & CRUD (Steps 6-8)
- Testing list returns
- Testing boolean operations
- Testing update operations
- Verifying method calls
- **File:** `UserServiceTest.java`

### Phase 4: Advanced Verification (Steps 9-10)
- ArgumentCaptor for inspecting arguments
- Verification modes (times, atLeast, never)
- **File:** `UserServiceTest.java`

### Phase 5: Advanced Mocking (Steps 11-14)
- Multiple mock behaviors
- Consecutive calls
- Exception mocking
- Argument matchers
- **File:** `UserServiceTest.java`

### Phase 6: Practice & Mastery
- Complete practice exercises
- Write your own tests
- Experiment and explore

## 🎯 What Makes This Different?

| Traditional Learning | This Project |
|---------------------|--------------|
| Read documentation | Write code yourself |
| Copy-paste examples | Fill in TODOs with hints |
| Passive learning | Active practice |
| No feedback | Immediate test results |
| Overwhelming | Step-by-step guidance |

## 💡 Key Concepts You'll Master

### JUnit 5 Assertions
```java
assertEquals(expected, actual)
assertTrue(condition)
assertFalse(condition)
assertThrows(Exception.class, () -> method())
```

### Mockito Basics
```java
@Mock                                    // Create fake object
@InjectMocks                             // Inject mocks
when(mock.method()).thenReturn(value)    // Define behavior
verify(mock).method()                    // Check it was called
```

### The AAA Pattern
```java
@Test
void testName() {
    // ARRANGE - Set up test data and mocks
    // ACT - Call the method you're testing
    // ASSERT - Verify the results
}
```

## 📚 Additional Resources

- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)
- [Martin Fowler on Mocks](https://martinfowler.com/articles/mocksArentStubs.html)

## 🏆 Learning Outcomes

After completing this guide, you will be able to:

- ✅ Write unit tests following industry best practices
- ✅ Use JUnit 5 assertions confidently
- ✅ Mock dependencies with Mockito
- ✅ Verify method interactions
- ✅ Test edge cases and exceptions
- ✅ Apply the AAA pattern consistently
- ✅ Use ArgumentCaptors to inspect arguments
- ✅ Understand when to use mocks vs real objects

## 🎓 Success Milestones

- [ ] **Bronze** - Complete EmailServiceTest (4 tests)
- [ ] **Silver** - Complete basic mocking (Steps 3-5)
- [ ] **Gold** - Complete all UserServiceTest (17 tests)
- [ ] **Diamond** - Complete practice exercises (25 total tests)

## 🤝 Tips for Success

1. **Don't skip steps** - Each builds on the previous
2. **Type, don't copy-paste** - Muscle memory helps learning
3. **Run tests frequently** - See immediate feedback
4. **Read error messages** - They teach you what's wrong
5. **Try before looking** - Struggle a bit before checking solutions
6. **Take breaks** - Learning is more effective with rest
7. **Experiment** - Change things to see what happens

## 🆘 Getting Help

1. Check `UNIT-TESTING-GUIDE.md` for explanations
2. Look at the Quick Reference section in the guide
3. Try googling the error message
4. Review `SOLUTIONS.md` (but try hard first!)

## 📝 What's Different About This Approach?

❌ **Not this:** Read examples → copy code → move on
✅ **But this:** Read guide → write code yourself → test → learn

The goal is **understanding**, not completion. Take your time!

---

**👉 Ready to start? Open `README-START-HERE.md` now!**

Happy Learning! 🎉
