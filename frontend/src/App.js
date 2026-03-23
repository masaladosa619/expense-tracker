import React, { useState, useEffect } from 'react';
import './App.css';

function App() {

  // state variables to store data
  const [expenses, setExpenses] = useState([]);
  const [categories, setCategories] = useState([]);
  const [total, setTotal] = useState(0);
  const [categorySpending, setCategorySpending] = useState({});
  const [lastFive, setLastFive] = useState([]);
  const [budgetMsg, setBudgetMsg] = useState('');

  // form state
  const [amount, setAmount] = useState('');
  const [description, setDescription] = useState('');
  const [date, setDate] = useState('');
  const [categoryId, setCategoryId] = useState('');

  // base url for backend
  const BASE = 'http://localhost:8080';

  // load all data when page opens
  useEffect(function () {
    fetchAll();
  }, []);

  // function to fetch all data from backend
  function fetchAll() {
    fetch(BASE + '/expenses')
      .then(function (res) { return res.json(); })
      .then(function (data) { setExpenses(data); })
      .catch(function (err) { console.log('Error fetching expenses:', err); });

    fetch(BASE + '/expenses/total')
      .then(function (res) { return res.json(); })
      .then(function (data) { setTotal(data); })
      .catch(function (err) { console.log('Error fetching total:', err); });

    fetch(BASE + '/expenses/category-spending')
      .then(function (res) { return res.json(); })
      .then(function (data) { setCategorySpending(data); })
      .catch(function (err) { console.log('Error fetching category spending:', err); });

    fetch(BASE + '/expenses/last-five')
      .then(function (res) { return res.json(); })
      .then(function (data) { setLastFive(data); })
      .catch(function (err) { console.log('Error fetching last five:', err); });

    fetch(BASE + '/expenses/budget')
      .then(function (res) { return res.text(); })
      .then(function (data) { setBudgetMsg(data); })
      .catch(function (err) { console.log('Error fetching budget:', err); });

    fetch(BASE + '/categories')
      .then(function (res) { return res.json(); })
      .then(function (data) { setCategories(data); })
      .catch(function (err) { console.log('Error fetching categories:', err); });
  }

  // function to add expense
  function handleAddExpense(e) {
    e.preventDefault();
    var newExpense = {
      amount: parseFloat(amount),
      description: description,
      date: date,
      categoryId: parseInt(categoryId)
    };
    fetch(BASE + '/expenses/add', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(newExpense)
    }).then(function () {
      // clear form and reload data
      setAmount('');
      setDescription('');
      setDate('');
      setCategoryId('');
      fetchAll();
    });
  }

  // function to delete expense
  function handleDelete(id) {
    fetch(BASE + '/expenses/delete/' + id, {
      method: 'DELETE'
    }).then(function () {
      fetchAll();
    });
  }

  // helper to get category name from id
  function getCategoryName(id) {
    for (var i = 0; i < categories.length; i++) {
      if (categories[i].id === id) {
        return categories[i].name;
      }
    }
    return 'Unknown';
  }

  return (
    <div className="app">
      <h1>Expense Tracker</h1>

      {/* budget alert */}
      <div className="budget-box">
        <p>{budgetMsg}</p>
      </div>

      {/* add expense form */}
      <div className="section">
        <h2>Add Expense</h2>
        <form onSubmit={handleAddExpense}>
          <input
            type="number"
            placeholder="Amount"
            value={amount}
            onChange={function (e) { setAmount(e.target.value); }}
            required
          />
          <input
            type="text"
            placeholder="Description"
            value={description}
            onChange={function (e) { setDescription(e.target.value); }}
            required
          />
          <input
            type="date"
            value={date}
            onChange={function (e) { setDate(e.target.value); }}
            required
          />
          <select value={categoryId} onChange={function (e) { setCategoryId(e.target.value); }} required>
            <option value="">Select Category</option>
            {categories.map(function (cat) {
              return <option key={cat.id} value={cat.id}>{cat.name}</option>;
            })}
          </select>
          <button type="submit">Add Expense</button>
        </form>
      </div>

      {/* total expense */}
      <div className="section">
        <h2>Total Expense</h2>
        <p className="total-amount">Rs. {total}</p>
      </div>

      {/* all expenses */}
      <div className="section">
        <h2>All Expenses</h2>
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Amount</th>
              <th>Description</th>
              <th>Date</th>
              <th>Category</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
            {expenses.map(function (exp) {
              return (
                <tr key={exp.id}>
                  <td>{exp.id}</td>
                  <td>Rs. {exp.amount}</td>
                  <td>{exp.description}</td>
                  <td>{exp.date}</td>
                  <td>{getCategoryName(exp.categoryId)}</td>
                  <td><button className="delete-btn" onClick={function () { handleDelete(exp.id); }}>Delete</button></td>
                </tr>
              );
            })}
          </tbody>
        </table>
      </div>

      {/* category wise spending */}
      <div className="section">
        <h2>Category-wise Spending</h2>
        <ul>
          {Object.keys(categorySpending).map(function (catId) {
            return (
              <li key={catId}>
                {getCategoryName(parseInt(catId))}: Rs. {categorySpending[catId]}
              </li>
            );
          })}
        </ul>
      </div>

      {/* last 5 transactions */}
      <div className="section">
        <h2>Last 5 Transactions</h2>
        <table>
          <thead>
            <tr>
              <th>Amount</th>
              <th>Description</th>
              <th>Date</th>
              <th>Category</th>
            </tr>
          </thead>
          <tbody>
            {lastFive.map(function (exp) {
              return (
                <tr key={exp.id}>
                  <td>Rs. {exp.amount}</td>
                  <td>{exp.description}</td>
                  <td>{exp.date}</td>
                  <td>{getCategoryName(exp.categoryId)}</td>
                </tr>
              );
            })}
          </tbody>
        </table>
      </div>
    </div>
  );
}

export default App;
