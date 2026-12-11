var idUpdate = -1;
var URL = "http://localhost:8080";

loadTable();
loadDepartment();
loadPosition();

function loadTable() {
  var keyword = $("#inputSearch").val().trim().toLowerCase();

  $.ajax({
    type: "GET",
    url: `${URL}/api/v1/accounts`,
    dataType: "json",
    success: function (response) {
      var filteredAccounts = response;

      if (keyword !== "") {
        filteredAccounts = response.filter(function (item) {
          return item.username.toLowerCase().indexOf(keyword) !== -1;
        });
      }

      $(".department-table-body").empty();

      if (filteredAccounts.length === 0) {
        $(".department-table-body").append(
          '<tr><td colspan="7" class="text-center">No account found!</td></tr>',
        );
        return;
      }

      for (var i = 0; i < filteredAccounts.length; i++) {
        $(".department-table-body").append(`<tr>
          <td>${filteredAccounts[i].id}</td>
          <td>${filteredAccounts[i].username}</td>
          <td>${filteredAccounts[i].fullName}</td>
          <td>${filteredAccounts[i].email}</td>
          <td>${filteredAccounts[i].departmentName != null ? filteredAccounts[i].departmentName : "-"}</td>
          <td>${filteredAccounts[i].positionName != null ? filteredAccounts[i].positionName : "-"}</td>
          <td>
            <a class="btn btn-warning" data-toggle="modal" href="#modal-id" onclick="editAccount(${filteredAccounts[i].id})">
              <span class="glyphicon glyphicon-pencil" aria-hidden="true"></span>
            </a>
            <button type="button" class="btn btn-danger" onclick="deleteAccount(${filteredAccounts[i].id})">
              <span class="glyphicon glyphicon-trash" aria-hidden="true"></span>
            </button>
          </td>
        </tr>`);
      }
    },
  });
}

function loadDepartment(selectedId, selectedName) {
  return $.ajax({
    type: "GET",
    url: `${URL}/api/v1/departments`,
    dataType: "json",
    success: function (response) {
      var select = $("#inputDepartment");
      select.html('<option value="">-- Select Department --</option>');

      response.forEach(function (department) {
        select.append(
          $("<option>").val(department.id).text(department.name),
        );
      });

      selectOption(select, selectedId, selectedName);
    },
  });
}

function loadPosition(selectedId, selectedName) {
  return $.ajax({
    type: "GET",
    url: `${URL}/api/v1/positions`,
    dataType: "json",
    success: function (response) {
      var select = $("#inputPosition");
      select.html('<option value="">-- Select Position --</option>');

      response.forEach(function (position) {
        select.append($("<option>").val(position.id).text(position.name));
      });

      selectOption(select, selectedId, selectedName);
    },
  });
}

function selectOption(select, selectedId, selectedName) {
  if (selectedId != null) {
    select.val(String(selectedId));
    return;
  }

  if (selectedName != null) {
    select.find("option").filter(function () {
      return $(this).text() === selectedName;
    }).prop("selected", true);
  }
}

$("#inputSearch").on("keypress", function (e) {
  if (e.which === 13) {
    e.preventDefault();
    loadTable();
  }
});

function getAccountFormData() {
  return {
    username: $("#inputUsername").val().trim(),
    fullName: $("#inputFullName").val().trim(),
    email: $("#inputEmail").val().trim(),
    departmentId: Number($("#inputDepartment").val()),
    positionId: Number($("#inputPosition").val()),
  };
}

function validateAccount(account) {
  if (
    account.username === "" ||
    account.fullName === "" ||
    account.email === "" ||
    account.departmentId === 0 ||
    account.positionId === 0
  ) {
    alert("Please enter all account information!");
    return false;
  }
  return true;
}

function create() {
  var newAccount = getAccountFormData();
  if (!validateAccount(newAccount)) return;

  $.ajax({
    type: "POST",
    url: `${URL}/api/v1/accounts`,
    data: JSON.stringify(newAccount),
    contentType: "application/json",
    success: function () {
      $("#modal-id").modal("hide");
      loadTable();
      alert("Create account successfully!");
    },
  });
}

function editAccount(id) {
  idUpdate = id;

  $.ajax({
    type: "GET",
    url: `${URL}/api/v1/accounts/${id}`,
    dataType: "json",
    success: function (response) {
      $("#inputUsername").val(response.username);
      $("#inputFullName").val(response.fullName);
      $("#inputEmail").val(response.email);

      loadDepartment(response.departmentId, response.departmentName);
      loadPosition(response.positionId, response.positionName);
    },
    error: function () {
      alert("Account not found!");
      $("#modal-id").modal("hide");
      loadTable();
    },
  });
}

function update() {
  var updateAccount = getAccountFormData();
  if (!validateAccount(updateAccount)) return;

  $.ajax({
    type: "PUT",
    url: `${URL}/api/v1/accounts/${idUpdate}`,
    data: JSON.stringify(updateAccount),
    contentType: "application/json",
    success: function () {
      $("#modal-id").modal("hide");
      loadTable();
      alert("Update account successfully!");
    },
  });
}

function deleteAccount(id) {
  if (!window.confirm("Bạn có chắc chắn muốn xóa account này không?")) return;

  $.ajax({
    type: "DELETE",
    url: `${URL}/api/v1/accounts/${id}`,
    success: function () {
      loadTable();
      alert("Delete account successfully!");
    },
  });
}

function resetModal() {
  $("#inputUsername").val("");
  $("#inputFullName").val("");
  $("#inputEmail").val("");
  $("#inputDepartment").val("");
  $("#inputPosition").val("");
  idUpdate = -1;
}

$("#modal-id").on("hidden.bs.modal", function () {
  resetModal();
});

$("#modal-id").on("show.bs.modal", function () {
  $(".modal-title").text(
    idUpdate === -1 ? "Create account" : "Update account",
  );
});

function save() {
  if (idUpdate === -1) {
    create();
  } else {
    update();
  }
}
