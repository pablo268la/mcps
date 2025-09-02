const {
    DocumentAnalysisClient,
    AzureKeyCredential,
  } = require("@azure/ai-form-recognizer");
  const { app } = require("@azure/functions");
  
  app.http("startAnalysing", {
    methods: ["POST"],
    authLevel: "anonymous",
    handler: async (request) => {
      const { url } = await request.json();
  
      const client = new DocumentAnalysisClient(
        process.env.FORM_RECOGNIZER_ENDPOINT,
        new AzureKeyCredential(process.env.FORM_RECOGNIZER_API_KEY)
      );
  
      const poller = await client.beginAnalyzeDocument(
        process.env.FORM_RECOGNIZER_CUSTOM_MODEL_ID,
        url,
        {
          onProgress: ({ status }) => {
            console.log(`status: ${status}`);
          },
        }
      );
  
      const {
        documents: [document],
      } = await poller.pollUntilDone();
  
      if (!document) {
        throw new Error("Expected at least one document in the result.");
      }
      return { body: JSON.stringify(document.fields) };
    },
  });