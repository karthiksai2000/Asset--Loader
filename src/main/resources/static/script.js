const BASE_URL = "/transactions"; // relative URL

// Helper to display transactions in a table
function displayTransactions(transactions) {
    if (!transactions || transactions.length === 0) {
        document.getElementById("result").innerHTML = "<p>No transactions found.</p>";
        return;
    }

    let html = "<table><tr><th>ID</th><th>Amount</th><th>Type</th><th>Date</th><th>Category</th></tr>";

    transactions.forEach(t => {
        html += `<tr>
                    <td>${t.id}</td>
                    <td>${t.amount}</td>
                    <td>${t.type}</td>
                    <td>${t.date}</td>
                    <td>${t.category}</td>
                 </tr>`;
    });

    html += "</table>";
    document.getElementById("result").innerHTML = html;
}

// 1. List all transactions
function fetchAllTransactions() {
    fetch(BASE_URL)
        .then(res => res.json())
        .then(data => displayTransactions(data))
        .catch(err => console.error(err));
}

// 2. Get transaction by ID
function fetchTransactionById() {
    const id = document.getElementById("transactionId").value;
    if (!id) return alert("Enter a transaction ID");

    fetch(`${BASE_URL}/${id}`)
        .then(res => res.json())
        .then(data => displayTransactions([data]))
        .catch(err => console.error(err));
}

// 3. Search by type
function fetchTransactionsByType() {
    const type = document.getElementById("transactionType").value;
    if (!type) return alert("Enter transaction type");

    fetch(`${BASE_URL}/search?type=${type}`)
        .then(res => res.json())
        .then(data => displayTransactions(data))
        .catch(err => console.error(err));
}

// 4. Filter by category
function fetchTransactionsByCategory() {
    const category = document.getElementById("transactionCategory").value;
    if (!category) return alert("Enter category");

    fetch(`${BASE_URL}/category/${category}`)
        .then(res => res.json())
        .then(data => displayTransactions(data))
        .catch(err => console.error(err));
}
