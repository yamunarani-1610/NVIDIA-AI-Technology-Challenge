print("Hello World")
print("NVIDIA AI Technology Challenge")
print("Day 1 - Python Baseline Assessment")

print("Addition of Two Numbers")

a = int(input("Enter first number: "))
b = int(input("Enter second number: "))

sum = a + b

print("Addition =", sum)

print("Even or Odd Checker")

number = int(input("Enter a number: "))

if number % 2 == 0:
    print("Even number")
else:
    print("Odd number")



print("Find the Largest of Two Numbers")

a = int(input("Enter first number: "))
b = int(input("Enter second number: "))

if a > b:
    print("Largest number =", a)

elif b > a:
    print("Largest number =", b)

else:
    print("Both numbers are equal")


print("Average of Three Numbers")

a = float(input("Enter first number: "))
b = float(input("Enter second number: "))
c = float(input("Enter third number: "))

average = (a + b + c) / 3

print("Average =", average)