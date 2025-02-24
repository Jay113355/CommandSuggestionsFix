package net.jay113355.commandsuggestionsfix.mixin;

import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.SuggestionContext;
import com.mojang.brigadier.tree.CommandNode;
import net.jay113355.commandsuggestionsfix.interfaces.ISuggestionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = CommandContextBuilder.class, remap = false)
public class MixinCommandContextBuilder<S> {

	@Redirect(
		method = "findSuggestionContext(I)Lcom/mojang/brigadier/context/SuggestionContext;",
		at = @At(
			value = "NEW",
			target = "com/mojang/brigadier/context/SuggestionContext"
		)
	)
	@SuppressWarnings({ "unchecked", "DataFlowIssue" })
	public SuggestionContext<S> onFindSuggestionContext(CommandNode<S> parent, int startPos) {
		SuggestionContext<S> context = new SuggestionContext<>(parent, startPos);
		( (ISuggestionContext<S>) context ).commandsuggestionsfix$setContext((CommandContextBuilder<S>) (Object) this);
		return context;
	}
}
