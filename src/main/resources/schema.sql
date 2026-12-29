CREATE TABLE Student (
	id SERIAL PRIMARY KEY,
	first_name VARCHAR(50) NOT NULL,
	last_name VARCHAR(50) NOT NULL,
	uni_email VARCHAR(100) NOT NULL,
);

CREATE TABLE Course(
	id SERIAL PRIMARY KEY,
	title VARCHAR(100) NOT NULL
);


CREATE TABLE Student_Course(
	student_id INTEGER REFERENCES Student(id),
	course_id INTEGER REFERENCES Course(id),
	grade FLOAT,
	PRIMARY KEY(student_id, course_id)
);