package net.jay113355.commandsuggestionsfix.mixin;

import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.SuggestionContext;
import net.jay113355.commandsuggestionsfix.interfaces.ISuggestionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = SuggestionContext.class, remap = false)
public class MixinSuggestionContext<S> implements ISuggestionContext<S> {
	@Unique
	public CommandContextBuilder<S> commandsuggestionsfix$context;

	@Override
	public void commandsuggestionsfix$setContext(CommandContextBuilder<S> context) {
		this.commandsuggestionsfix$context = context;
	}

	@Override
	public CommandContextBuilder<S> commandsuggestionsfix$getContext() {
		return commandsuggestionsfix$context;
	}
}
