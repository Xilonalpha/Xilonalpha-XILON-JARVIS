# Local inference recovery
- Identity paraphrases bypass GGUF only for anchored social intents.
- Reduce auxiliary context and history; reflection is opt-in for new preferences.
- Separate CPU prefill and decode threads in normal resource conditions.
- Request cooperative cancellation after 90 seconds without stage or text progress. A native backend that ignores cancellation still requires process restart; do not free an active context.
- Device validation pending: CPU-only GGUF, text then TTS then continuous voice, record first token and batch timings. No new model or cloud dependency.
