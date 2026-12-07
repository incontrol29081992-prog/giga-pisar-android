package ru.gigapisar.model

object ModelConfig {
    const val DIRECTORY_NAME = "gigaam"
    const val MODEL_FILE_NAME = "v4_ctc.int8.onnx"
    const val VOCAB_FILE_NAME = "v4_ctc_e2e_vocab.txt"
    const val READY_FILE_NAME = ".ready"

    // Hugging Face is often slow or blocked in Russia. When a GitHub mirror of the
    // files exists, put it first in the lists below.
    private const val HUGGING_FACE = "https://huggingface.co/istupakov/gigaam-v4-onnx/resolve/main/"

    val MODEL_URLS =
        listOf(
            "$HUGGING_FACE$MODEL_FILE_NAME?download=true",
        )

    val VOCAB_URLS =
        listOf(
            "$HUGGING_FACE$VOCAB_FILE_NAME?download=true",
        )

    const val EXPECTED_MODEL_SIZE = 247_197_219L
    const val MODEL_SHA256 =
        "0baf443323183ebd8570fdf22c2221820dd37a2d4f2e22cd44ba53c35ea7479a"
    const val VOCAB_SHA256 =
        "c6a37fab667d53c37e66835c90083808daa116c3993c5e93ce518b5a3896de6e"
    const val VOCAB_SIZE = 146
    const val BLANK_ID = 145
}
