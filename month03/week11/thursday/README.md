Дасгал 2A
Polymorphism ба дараалал
Cafe cafe = new Cafe();
cafe.join(new LunchCustomer("Ану"));
cafe.join(new TeaCustomer("Билгүүн"));
cafe.join(new Customer("Гэрэл"));
cafe.totalMinutes()
cafe.serveNext().getName()
cafe.totalMinutes()
8 — 5 + 1 + 2
"Ану"
3
Дасгал 2B
Алхам бүрийн served
new Simulation(42, 0)-д кофе «Бат», цай «Сараа» нэмээд step()-ийг 4 удаа. Алхам бүрийн дараах getServed()?

0, 0, 1, 2 — Бат 3 дахь минутад, Сараа 4 дэх минутад дуусна
Дасгал 2C
Queue ба stack
Хоёр жагсаалтад «А», «Б», «В»-г дараалан нэмэв. Queue-ээс remove(0), stack-аас remove(size() - 1)-ийг тус бүр хоёр удаа хийвэл ямар дарааллаар гарах вэ?

Queue: А, Б
Stack: В, Б