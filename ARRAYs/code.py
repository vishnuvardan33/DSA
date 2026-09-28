import streamlit as st

st.title("Simple Calculator")

num1 = st.number_input("Enter a number")
num2 = st.number_input("Enter another number")

operation = st.selectbox(
    "Choose operation",
    ["add", "subtract", "multiply", "divide"]
)

if st.button("calculate"):
    if operation == "add":
        result = num1 + num2
    elif operation == "subtract":
        result = num1 - num2
    elif operation == "multiply":
        result = num1 * num2
    else:
        result = num1 / num2 if num2 != 0 else "Cannot divide by zero"

    st.success(f"Result: {result}")