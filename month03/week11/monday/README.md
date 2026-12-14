BlueJ-ийн диаграмд хөндий толгойтой сум хэдэн класс руу чиглэж байна? TeaCustomer-ийн кодыг уншаад super(customerName) юу хийдгийг тайлбарла.

1. Гурван сум, бүгд Customer руу: цай, кофе, хоол бүгд үйлчлүүлэгч.
2. super(customerName) — Customer-ийн constructor-ийг дуудаж нэрийг хадгална (10-р долоо хоногийн Key шиг).

CoffeeCustomer-д method-ийн нэрийг getServiceMinute (s-гүй) болгоод Compile.
Одоо @Override-ийг устгаад Compile → Test All.
1. Compile алдаа: method does not override or implement a method from a supertype.
2. Compile хийгдэнэ, гэхдээ 3 тест улаан (coffeeTakesThree, describeUsesTheOverride, totalAddsEveryKind): шинэ, өөр нэртэй method болсон тул кофе 2 минут хэвээр. @Override энэ алдааг compile дээр барина.

ArrayList<Customer> people = new ArrayList<>();
people.add(new Customer("Номин"));
people.add(new TeaCustomer("Сараа"));
people.add(new CoffeeCustomer("Бат"));
people.add(new LunchCustomer("Тэмүүлэн"));
for (Customer customer : people) {
    System.out.println(customer.describe());
}
Номин — 2 мин
Сараа — 1 мин
Бат — 3 мин
Тэмүүлэн — 5 мин

Cafe cafe = new Cafe();
cafe.join(new CoffeeCustomer("Бат"));
cafe.join(new TeaCustomer("Сараа"));
cafe.join(new LunchCustomer("Тэмүүлэн"));
cafe.totalMinutes()
cafe.serveNext().getName()
cafe.totalMinutes()
cafe.join(new Customer("Номин"));
cafe.serveNext().getName()
cafe.getLineLength()
cafe.totalMinutes()
9
"Бат"
6
"Сараа"
2 — Тэмүүлэн, Номин
7