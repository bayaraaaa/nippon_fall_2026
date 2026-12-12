2B
Команд	    Хаана	                            history
go east	    лобби	                            [гудамж]
go north	анги	                            [гудамж, лобби]
back	    лобби 	                            [гудамж]
go south	цайны газар	                        [гудамж, лобби]
go east	    Тэр зүгт гарц алга! — цайны газар	[гудамж, лобби] (хана stack-д орохгүй)
back	    лобби	                            [гудамж]
back	    гудамж 	                            []
back	    Буцах газар алга! — гудамж	        []

2D
1. history.add(currentRoom);-ийг if (next == null)-ийн дээр зөөх.
2. history.remove(history.size() - 1)-ийг history.remove(0) болгох.
3. remove-ийг get болгох.

1. wallIsNotRemembered — хана руу оролдсон ч stack-д орно
2. backReturnsToTheLastRoom, backTwiceRetracesTheWalk — хамгийн эхний өрөө (гудамж) рүү үсэрнэ: stack биш, дараалал (queue) болсон
3. backTwiceRetracesTheWalk — оргил хэзээ ч гарахгүй тул лоббид гацна