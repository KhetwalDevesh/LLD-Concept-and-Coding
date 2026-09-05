PROJECT ?= .

compile:
	cd .. && find DesignPatterns/$(PROJECT) -name "*.java" | xargs javac

run:
	cd .. && java $$(echo "DesignPatterns/$(MAIN)" | sed 's|/|.|g' | sed 's|\.java$$||')

clean:
	find $(PROJECT) -name "*.class" -delete
