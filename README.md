# COMP 303 setup

A practice project for checking your setup before the first class. It has nothing to work
on, only the course's dev container configuration, in `.devcontainer`. Every week's
project comes with its own configuration.

1. Install Docker, and VS Code with its Dev Containers extension, as described on the
   [course website](https://rice-comp303.pages.dev/setup.html).
2. In a terminal on your machine, clone this repository:

   ```
   git clone https://github.com/RICE-COMP303-MAIN/setup
   ```

3. Open the `setup` folder in VS Code. When it offers to reopen the folder to develop in
   a container, accept. The first time will take a few minutes. It should be faster on
   subsequent opens.
4. In VS Code's terminal, check that you're inside the container:

   ```
   whoami
   pwd
   ```

   They should print `comp303` and `/workspaces/setup`.
