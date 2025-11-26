const {test,expect} = require('@playwright/test');

test("Validate Login", async function({page}) {
    await page.goto("http://localhost:8080/realms/aspl-realm/protocol/openid-connect/auth?response_type=code&client_id=aspl-open-id&redirect_uri=http%3A%2F%2Flocalhost%3A3000&code_challenge=SF_AJqNTWgvdeypR-aXbKvEUpa2IhUhLJ0kKBQ8MNJk&code_challenge_method=S256&scope=profile+openid&state=customLoginState");

    await page.locator("input[name='username']").type("vishalp", {delay: 200});

    await page.locator("input[name='password']").fill("12345");

    await page.locator("input[type='submit']").click();

    // await page.waitForTimeout(5000);

    await expect(page).toHaveTitle("Audilytics Solutions Pvt. Ltd.")

    await expect(page).toHaveURL(/localhost:3000/);

});