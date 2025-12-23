CREATE TABLE media_file (
    id SERIAL PRIMARY KEY,
    fileName VARCHAR(255),
    fileUrl VARCHAR(255),
    fileSize BIGINT,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

insert into media_file (fileName, fileUrl, fileSize, createdAt) values('testName', 'www.testUrl.com/test', 2, '2022-10-10 11:30:30');

select * from media_file;