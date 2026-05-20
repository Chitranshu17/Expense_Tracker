package com.example.ExpenseTracker.Controller;

import com.example.ExpenseTracker.Entity.Expense;
import com.example.ExpenseTracker.dto.ExpenseDTO;
import com.example.ExpenseTracker.services.expense.ExpenseService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/expense")
@CrossOrigin("*") ///allowing your backend to accept requests from different origins
/// (like a frontend running on a different port or domain)
public class ExpenseController {
    private final ExpenseService expenseService;



    ///  @PostMapping
    /// This tells Spring: “This method should run when the client makes a POST request.”
    /// Example: Someone sends data from Postman or a frontend app to http://localhost:8080/expenses.

    @PostMapping
    public ResponseEntity<?> postExpense(@RequestBody ExpenseDTO dto){

        ///  Calls the postExpense() method in your service layer.
        ///
        /// This method probably converts the dto to an entity and saves it in the database.
        ///
        /// The saved Expense entity is returned and stored in createdExpense.
        Expense createdExpense = expenseService.postExpense(dto);


        ///  If the service successfully saved the expense (createdExpense is not null):
        ///
        /// Return HTTP status 201 Created along with the saved Expense object.
        ///
        /// If something went wrong and the expense wasn't saved:
        ///
        /// Return HTTP status 400 Bad Request with no body.
        if(createdExpense!=null){
            return  ResponseEntity.status(HttpStatus.CREATED).body(createdExpense);
        }
        else return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @GetMapping("/all")
    ///  ResponseEntity<?> is a wrapper for HTTP responses in Spring. It lets you:
    /// Control the HTTP status code (e.g., 200, 404, 500)
    /// Return data in the response body (JSON, text, etc.)
    public ResponseEntity<?> getAllExpenses(){
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getExpenseById(@PathVariable long id){
        try{
            return ResponseEntity.ok(expenseService.getExpenseById(id));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Not Found");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateExpense(@PathVariable long id, @RequestBody ExpenseDTO dto){
        try{
            return ResponseEntity.ok(expenseService.updateExpense(id,dto));
        }
        catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went Wrong");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExpense(@PathVariable long id){
        try {
            expenseService.deleteExpense(id);
            return ResponseEntity.ok(null);
        }catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }catch (Exception e ){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("No record to delete");
        }
    }
}


///  What This Method Does in Simple Terms
///
/// Accepts an ExpenseDTO (expense data) from the client.
///
/// Passes it to the service layer to save it.
///
/// If saved successfully → returns 201 Created with the saved data.
///
/// If not → returns 400 Bad Request.




///  public ResponseEntity<?>
///
/// This is the return type of the method.
///
/// ResponseEntity<?> means:
///
/// You're returning a full HTTP response (with status code + optional data).
///
/// The ? means: "It can return any type of data" (you could use Expense, String, etc., instead of ? for clarity).
///
/// 🔹 postExpense(...)
///
/// This is just the name of the method.
///
/// You can name it anything (addExpense(), saveExpense()), but postExpense is descriptive.
///
/// 🔹 @RequestBody ExpenseDTO dto
///
/// This tells Spring: “Take the JSON data from the request and map it to this Java object (dto).”
///
/// ExpenseDTO is the class that defines the fields you expect from the client — like title, amount, date, etc
