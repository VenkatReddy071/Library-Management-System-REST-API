package com.example.demo.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.constants.BorrowStatus;
import com.example.demo.entity.BookEntity;
import com.example.demo.entity.BorrowEntity;
import com.example.demo.entity.MemberEntity;
import com.example.demo.exceptions.BussinessException;
import com.example.demo.repositry.BooksRepositry;
import com.example.demo.repositry.BorrowRepositry;
import com.example.demo.repositry.MembersRepositry;
import com.example.demo.request.FiltersRequest;
import com.example.demo.request.MakeABorrow;
import com.example.demo.request.UpdateBorrowRequest;
import com.example.demo.response.BorrowResponse;
import com.example.demo.response.Response;
import com.example.demo.service.BorrowsService;
import com.example.demo.utils.ReusableMethods;

import jakarta.transaction.Transactional;

@Service
public class BorrowServiceImpl implements BorrowsService {

	@Autowired
	private ReusableMethods methods;

	@Autowired
	private BorrowRepositry borrowRepositry;

	@Autowired
	private MembersRepositry membersRepositry;

	@Autowired
	private BooksRepositry booksRepositry;

	@Override
	@Transactional
	public Response createBorrow(MakeABorrow borrow) {
		Optional<MemberEntity> member = membersRepositry.findById(borrow.getMemberId());
		if (member.isEmpty()) {
			throw new BussinessException("Member details is not found.!", HttpStatus.NO_CONTENT.value());
		}
		Optional<BookEntity> book = booksRepositry.findById(borrow.getBookId());
		if (book.isEmpty()) {
			throw new BussinessException("Book details is not found.!", HttpStatus.NO_CONTENT.value());
		}
		BookEntity existedBook = book.get();
		if (existedBook.getAvaliableCopies() <= 0) {
			throw new BussinessException("A book has no avaliable copies.!", HttpStatus.NO_CONTENT.value());
		}
		BorrowEntity borrowEntity = new BorrowEntity();
		borrowEntity.setMembersBarrow(member.get());
		borrowEntity.setBooks(existedBook);
		borrowEntity.setBorrowDate(LocalDateTime.now());
		borrowEntity.setDueDate(LocalDateTime.now().plusDays(15));
		borrowEntity.setStatus(BorrowStatus.BORROWED);
		borrowRepositry.save(borrowEntity);

		existedBook.setAvaliableCopies(existedBook.getAvaliableCopies() - 1);

		booksRepositry.save(existedBook);
		return methods.mapResponse("Borrow created successfully", "00");
	}

	@Override
	public Response deleteBorrow(Integer id) {
		Optional<BorrowEntity> borrow = borrowRepositry.findById(id);
		if (borrow.isEmpty()) {
			throw new BussinessException("A Borrow is not found with these id", HttpStatus.NOT_FOUND.value());
		}
		Optional<BookEntity> book = booksRepositry.findById(borrow.get().getBooks().getId());
		if (book.isEmpty()) {
			throw new BussinessException("A Book is not found with these id", HttpStatus.NOT_FOUND.value());
		}

		BookEntity books = book.get();
		books.setAvaliableCopies(books.getAvaliableCopies() + 1);
		booksRepositry.save(books);
		borrowRepositry.deleteById(id);
		return methods.mapResponse("Borrow deleted successfully", "00");
	}

	@Override
	public List<BorrowResponse> findAllBorrows(FiltersRequest request) {

		List<BorrowEntity> allBorrows = borrowRepositry.findAll();

		return allBorrows.stream().map(this::mapResponse).toList();
	}

	@Override
	public List<BorrowResponse> findBorrowsByBookId(Integer id) {
		Optional<BookEntity> book = booksRepositry.findById(id);
		if (book.isEmpty()) {
			throw new BussinessException("Book not found with these exception", HttpStatus.NOT_FOUND.value());
		}
		List<BorrowEntity> borrow = book.get().getBarrowBook();

		return borrow.stream().map(this::mapResponse).toList();
	}

	@Override
	public List<BorrowResponse> findBorrowsByMembersId(Integer id) {
		Optional<MemberEntity> member = membersRepositry.findById(id);
		if (member.isEmpty()) {
			throw new BussinessException("Member not found with these id", HttpStatus.NOT_FOUND.value());
		}

		List<BorrowEntity> borrow = member.get().getBorrowEntities();

		return borrow.stream().map(this::mapResponse).toList();
	}

	@Override
	@Transactional
	public Response updateBorrow(UpdateBorrowRequest request) {

	    Optional<BorrowEntity> borrow =
	            borrowRepositry.findById(request.getId());

	    if (borrow.isEmpty()) {
	        throw new BussinessException(
	                "Borrow is not found with this id",
	                HttpStatus.NOT_FOUND.value()
	        );
	    }

	    BorrowEntity oldBorrow = borrow.get();

	    
	    if (oldBorrow.getStatus() == BorrowStatus.RETURNED) {
	        throw new BussinessException(
	                "Book is already returned",
	                HttpStatus.BAD_REQUEST.value()
	        );
	    }

	  
	    BookEntity book = oldBorrow.getBooks();

	    if (book == null) {
	        throw new BussinessException(
	                "Book details not found for this borrow",
	                HttpStatus.NOT_FOUND.value()
	        );
	    }

	    
	    oldBorrow.setStatus(BorrowStatus.RETURNED);
	    oldBorrow.setReturnDate(LocalDateTime.now());

	   
	    book.setAvaliableCopies(
	            book.getAvaliableCopies() + 1
	    );

	 
	    booksRepositry.save(book);
	    borrowRepositry.save(oldBorrow);

	    return methods.mapResponse(
	            "Borrow updated successfully",
	            "00"
	    );
	}

	public BorrowResponse mapResponse(BorrowEntity request) {
		BorrowResponse res = new BorrowResponse();
		res.setBorrowDate(request.getBorrowDate());
		res.setDueDate(request.getDueDate());
		res.setId(request.getId());
		res.setReturnDate(request.getReturnDate());
		res.setStatus(request.getStatus());
		res.setBooks(methods.mapResponseBook(request.getBooks()));
		res.setMembers(methods.mapResponse(request.getMembersBarrow()));
		return res;

	}

}
