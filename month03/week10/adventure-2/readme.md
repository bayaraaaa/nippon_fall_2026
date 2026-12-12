3A
1. Game.play → Parser.parse → new Command("take", "ном")
2. → Game.processCommand → Game.takeItem("ном") → Room.removeItem("ном")
3. → bag.add(item) → "Авлаа: ном" буцна.
4A
1. "look".split(" ")
2. "go  east".split(" ")
3. "go  east".split(" +")
4. "  go east".split(" +")
5. "".split(" +").length

1. [look] — нэг үг
2. [go, , east] — хоёр зайн дунд хоосон үг гарна
3. [go, east]
4. [, go, east] — эхний зайн өмнө хоосон үг: тиймээс эхлээд trim()
5. 1 — хоосон мөрөнд ганц хоосон үг ""

6C
Object bench: new Game() → play-ийг дараалан дууд: "go east", "go north", "take ном", "take ном", "TAKE маркер", "look", "take", "dance". Хариу бүрийг эхлээд таамагла.

1. Чи iCode Академийн лоббид байна. / Гарц: north east south west
2. Чи ангид байна. / Гарц: east south / Эд зүйл: ном маркер
3. Авлаа: ном
4. Энд тийм зүйл алга! — ном аль хэдийн цүнхэнд
5. Авлаа: маркер — toLowerCase
6. Чи ангид байна. / Гарц: east south — эд зүйлгүй тул хоёр мөр
7. Юуг авах вэ?
8. Ийм команд мэдэхгүй: dance