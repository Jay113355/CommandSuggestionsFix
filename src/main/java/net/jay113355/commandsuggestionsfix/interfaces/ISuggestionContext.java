package net.jay113355.commandsuggestionsfix.interfaces;

import com.mojang.brigadier.context.CommandContextBuilder;

public interface ISuggestionContext<S> {
	void commandsuggestionsfix$setContext(CommandContextBuilder<S> context);
	CommandContextBuilder<S> commandsuggestionsfix$getContext();
}
