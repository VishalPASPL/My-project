const {test, expect} = require('@playwright/test');

test("Verify Application title", async ({page}) =>{
 //
    await page.goto("https://www.google.com");
    const url = await page.url();
    console.log("title is: " + url);

    const title = await page.title();
    console.log("title is: " + title);

    await expect(page).toHaveTitle("Google");
})