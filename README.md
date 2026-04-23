# E-Commerce Elena Rest API 

###
წინამდებარე დავალებაში/პროექტში, მინდოდა მევარჯიშა მეთოდების შექმნაში და მონაცემთა ბაზასთან კავშირისა დამყარებასა და გამოყენებაში, ასევე ტოკენის გამოყენებაში და კოფიგურაციაში.

### ფუნქციონალები

- JWT ავტენტიფიკაცია: გვაქვს უსაფრთხო ავტორიზაცია და ტოკენის გენერაცია (ასევე Refresh Token-ი)
- მომხმარებელი გადის რეგისტრაციას, შემდეგ ავტორიზაციას და მხოლოდ შემდეგ რაც დადასტურდება მისი როლი,
ჩვენს შემთხვევაში ის, ადმინია -> `ROLE_ADMIN` თუ მომხმარებელი -> `ROLE_CUSTOMER` გადადის აპლიკაციის სხვა ფუნქციების მოხმარებაზე.
- `ROLE_ADMIN` - ის შემთხვევაში, ადმინისტრატორს შეუძლია კატეგორიის დამატება, შეცვლა, წაშლა , პროდუქციის კრუდი და სხვა. 
- `ROLE_CUSTOMER` - ის შემთხვევაში, მომხმარებელს შეუძლია ქართში,  დამატება პროდუქციის, ასევე გვაქვს ორდერის შექმნის ფუნქცია, სადაც ადმინისტრატორს აქვს უფლება შეცვალოს
ორდერის სტატუსი, ასევე შეუძლია ნახოს თავისი პროფაილი.
- როლების გარჩევა ხდება ემაილის დაბოლოების მეშვეობით `@elena-shop.com` - ჩვენს შემთხვევაში ეკუთვნის ადმინისტრატორს, კომპანიის ადმინს, ხოლო ყველა დანარჩენი ეკუთვნის
მომხმარებელს. 
- ასევე გვაქვს გამოყენებული პაროლების შიფრაცია.
- Enum ტიპის კლასები შესაბამისი სტატუსების შესანახად.
- იმისათვის რომ რეალურ პროექტს მიმსგავსებული ყოფილიყო მონაც.ბაზა გამოვიყენე შემდეგი jdbc:h2:file:./elenashop_db ანუ აქვე შევქმენი ფაილი რათა, 
რეგისტრირებული მომხმარებელი არ დამკარგვოდა და ხელმეორედ არ დასჭირვებოდა რესგიტრაცია აპლიკაციის გათიშვა ჩართვისას.
- ასევე შექმნილია კავშირები @OneToMany და @ManyToOne

- ყველაფერი მუშაობს : http://localhost:8080/swagger-ui/index.html#/
- ყველაფერი მუშაობს ჰიბერნეტზე აქ: http://localhost:8080/h2-console/login.jsp?jsessionid=58c2f72f28a98ed66d60756c39f52fc2

***  ***

## `ენდფოინთები`

### `auth-controller` - შედგება:

- `Post` /api/auth/register
- `Post` /api/auth/login

### `customer-controller` - შედგება:

- `Get` /api/customers/profile
- `Get` /api/customers/admin/{id}
- `Get` /api/customers/admin/search
- `Get` /api/customers/admin/all

### `category-controller` - შედგება:

- `Put` /api/categories/admin/update
- `Post` /api/categories/admin/create
- `Get` /api/categories/{id}
- `Get` /api/categories/search
- `Get` /api/categories/all
- `Delete` /api/categories/delete

### `product-controller` - შედგება:

- `Put` /api/products/admin/update/{id}
- `Post` /api/products/admin/create
- `Get` /api/products/{id}
- `Get` /api/products/search/name
- `Get` /api/products/all
- `Delete` /api/products/admin/delete/{id}

### `order-controller` - შედგება:

- `Post` /api/orders/create
- `Patch` /api/orders/admin/{orderId}/status
- `Get` /api/orders/customer/{customerId}
- `Get` /api/orders/admin/all
- `Delete` /api/orders/admin/delete/{orderId}

### `order-item-controller` - შედგება:

- `Get` /api/order-items/{id}
- `Get` /api/order-items/order/{orderId}
